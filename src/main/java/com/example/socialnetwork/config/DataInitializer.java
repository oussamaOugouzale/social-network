package com.example.socialnetwork.config;

import com.example.socialnetwork.entity.Comment;
import com.example.socialnetwork.entity.Location;
import com.example.socialnetwork.entity.Post;
import com.example.socialnetwork.entity.Tag;
import com.example.socialnetwork.entity.User;
import com.example.socialnetwork.repository.CommentRepository;
import com.example.socialnetwork.repository.PostRepository;
import com.example.socialnetwork.repository.TagRepository;
import com.example.socialnetwork.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;



@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final TagRepository tagRepository;
    private final CommentRepository commentRepository;

    public DataInitializer(UserRepository userRepository, PostRepository postRepository, TagRepository tagRepository, CommentRepository commentRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
        this.tagRepository = tagRepository;
        this.commentRepository = commentRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("🚀 Initialisation des données de test (Volume & Compression)...");

        // 1. Création des Tags
        Tag javaTag = createTag("java");
        Tag springTag = createTag("springboot");
        Tag apiTag = createTag("api");
        Tag devopsTag = createTag("devops");
        Tag funTag = createTag("fun");

        // 2. Création des Utilisateurs "VIP" (Pour vos tests manuels)
        User alice = createUser("Alice", "Martin", "alice@test.com", "Paris");
        User bob = createUser("Bob", "Dupont", "bob@test.com", "Lyon");
        User charlie = createUser("Charlie", "Renard", "charlie@test.com", "Marseille");

        // 3. TEST COMPRESSION (GZIP) : Création d'un Post avec un texte TRÈS long (> 1KB)
        // Ce texte lorem ipsum fait environ 2KB.
        String longText = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum. " +
                "Sed ut perspiciatis unde omnis iste natus error sit voluptatem accusantium doloremque laudantium, totam rem aperiam, eaque ipsa quae ab illo inventore veritatis et quasi architecto beatae vitae dicta sunt explicabo. Nemo enim ipsam voluptatem quia voluptas sit aspernatur aut odit aut fugit, sed quia consequuntur magni dolores eos qui ratione voluptatem sequi nesciunt. Neque porro quisquam est, qui dolorem ipsum quia dolor sit amet, consectetur, adipisci velit, sed quia non numquam eius modi tempora incidunt ut labore et dolore magnam aliquam quaerat voluptatem. " +
                "Ut enim ad minima veniam, quis nostrum exercitationem ullam corporis suscipit laboriosam, nisi ut aliquid ex ea commodi consequatur? Quis autem vel eum iure reprehenderit qui in ea voluptate velit esse quam nihil molestiae consequatur, vel illum qui dolorem eum fugiat quo voluptas nulla pariatur? " +
                "At vero eos et accusamus et iusto odio dignissimos ducimus qui blanditiis praesentium voluptatum deleniti atque corrupti quos dolores et quas molestias excepturi sint occaecati cupiditate non provident, similique sunt in culpa qui officia deserunt mollitia animi, id est laborum et dolorum fuga. Et harum quidem rerum facilis est et expedita distinctio. Nam libero tempore, cum soluta nobis est eligendi optio cumque nihil impedit quo minus id quod maxime placeat facere possimus, omnis voluptas assumenda est, omnis dolor repellendus.";

        // Utilisation de new HashSet<>(Set.of(...)) pour éviter l'erreur UnsupportedOperationException
        Post heavyPost = createPost(alice, "TEST GZIP : Ce post contient un très long texte pour tester la compression", new HashSet<>(Set.of(javaTag, springTag)));
        // On met à jour le texte directement pour être sûr de la longueur
        heavyPost.setText(longText);
        postRepository.save(heavyPost);

        // 4. TEST PAGINATION : Génération de 25 utilisateurs supplémentaires
        for (int i = 1; i <= 25; i++) {
            User u = createUser("User" + i, "Nom" + i, "user" + i + "@example.com", "Ville" + i);

            // Chaque user crée un post
            createPost(u, "Ceci est le post numéro " + i + " généré automatiquement.", new HashSet<>(Set.of(funTag)));
        }

        // 5. Création de Posts spécifiques pour tester les Filtres
        Post p2 = createPost(bob, "Quelqu'un connaît une bonne API météo ?", new HashSet<>(Set.of(apiTag)));
        Post p3 = createPost(charlie, "Le DevOps c'est la vie, GitLab CI c'est top.", new HashSet<>(Set.of(devopsTag)));

        // 6. Création de Commentaires (Pour tester Get Comments by Post/User)
        createComment(bob, heavyPost, "Wow, quel long texte !");
        createComment(charlie, heavyPost, "Effectivement, parfait pour GZIP.");
        createComment(alice, p2, "Essaye OpenWeatherMap.");

        System.out.println("✅ Données insérées avec succès !");
        System.out.println("📊 Stats : " + userRepository.count() + " Users, " + postRepository.count() + " Posts.");
        System.out.println("👉 ID Alice (Pour tester) : " + alice.getId());
        System.out.println("👉 ID Post GZIP (Pour tester) : " + heavyPost.getId());
    }


    private User createUser(String firstName, String lastName, String email, String city) {
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setTitle("mr");
        user.setPhone("+33612345678");
        user.setPicture("https://i.pravatar.cc/150?u=" + email); // Image aléatoire sympa

        Location loc = new Location();
        loc.setCity(city);
        loc.setCountry("France");
        loc.setStreet("Rue Principale");
        loc.setState("Region");
        loc.setTimezone("+1:00");
        user.setLocation(loc);

        return userRepository.save(user);
    }

    private Tag createTag(String name) {
        Tag tag = new Tag();
        tag.setName(name);
        return tagRepository.findByName(name).orElseGet(() -> tagRepository.save(tag));
    }

    private Post createPost(User owner, String text, Set<Tag> tags) {
        Post post = new Post();
        post.setOwner(owner);
        post.setText(text);
        post.setImage("https://picsum.photos/seed/" + text.length() + "/200/300"); // Image aléatoire
        post.setLikes(0);
        post.setTags(tags);
        return postRepository.save(post);
    }

    private void createComment(User owner, Post post, String message) {
        Comment comment = new Comment();
        comment.setOwner(owner);
        comment.setPost(post);
        comment.setMessage(message);
        commentRepository.save(comment);
    }
}