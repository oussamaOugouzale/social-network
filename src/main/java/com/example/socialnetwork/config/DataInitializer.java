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
        System.out.println("🚀 Initialisation des données de test...");

        User alice = createUser("Alice", "Martin", "alice@test.com", "Paris");
        User bob = createUser("Bob", "Dupont", "bob@test.com", "Lyon");
        User charlie = createUser("Charlie", "Renard", "charlie@test.com", "Marseille");

        Tag javaTag = createTag("java");
        Tag springTag = createTag("springboot");
        Tag apiTag = createTag("api");

        Post p1 = createPost(alice, "Mon premier post sur Java !", Set.of(javaTag, springTag));
        Post p2 = createPost(bob, "Quelqu'un connaît une bonne API météo ?", Set.of(apiTag));
        Post p3 = createPost(alice, "J'adore le développement Backend.", Set.of(javaTag));

        createComment(bob, p1, "Bravo Alice, super contenu !");
        createComment(charlie, p1, "Je suis d'accord, très utile.");
        createComment(alice, p2, "Essaye OpenWeatherMap, c'est top.");

        System.out.println("✅ Données insérées avec succès !");

        System.out.println("👉 ID Alice : " + alice.getId());
        System.out.println("👉 ID Bob   : " + bob.getId());
        System.out.println("👉 ID Post1 : " + p1.getId());
    }


    private User createUser(String firstName, String lastName, String email, String city) {
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setTitle("mr");
        user.setPhone("+33612345678");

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
        post.setImage("https://picsum.photos/200/300");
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