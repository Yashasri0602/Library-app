package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with 10 authors and 10 books on application startup.
 *
 * Uses a guard (count() == 0) so data is only inserted once even if the
 * application is restarted without recreating the schema.
 *
 * Entities are saved via the repositories directly to avoid triggering
 * the duplicate-name check in AuthorService (which is a feature, not a bug,
 * but would fail on re-seed).
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private AuthorRepository authorRepository;
    @Autowired private BookRepository   bookRepository;

    @Override
    public void run(String... args) {
        // Guard: only seed when tables are empty
        if (authorRepository.count() > 0) {
            System.out.println("ℹ️  Database already populated — skipping seed.");
            return;
        }

        // ============================================================
        //  10 Authors
        // ============================================================
        Author a1 = authorRepository.save(new Author("Cormac McCarthy",
                "American",
                "Pulitzer Prize-winning novelist known for his stark, unsparing prose and " +
                "exploration of violence, morality, and survival in the American West and South. " +
                "His works include No Country for Old Men and The Road."));

        Author a2 = authorRepository.save(new Author("Donna Tartt",
                "American",
                "Author of literary fiction celebrated for richly detailed, suspenseful narratives. " +
                "Her debut novel The Secret History became a modern classic, and The Goldfinch " +
                "won the Pulitzer Prize for Fiction in 2014."));

        Author a3 = authorRepository.save(new Author("Khaled Hosseini",
                "Afghan-American",
                "Physician-turned-novelist whose debut The Kite Runner became a worldwide " +
                "bestseller. His works explore Afghan culture, family bonds, and the cost of " +
                "war through deeply emotional storytelling."));

        Author a4 = authorRepository.save(new Author("Hilary Mantel",
                "British",
                "Two-time Booker Prize winner best known for the Wolf Hall trilogy, a sweeping " +
                "fictionalisation of Thomas Cromwell's rise in the court of Henry VIII. " +
                "Regarded as one of the greatest British novelists of her generation."));

        Author a5 = authorRepository.save(new Author("Colson Whitehead",
                "American",
                "Two-time Pulitzer Prize-winning author celebrated for blending genre fiction " +
                "with incisive social commentary. The Underground Railroad reimagines the " +
                "historical freedom network as a literal railway system."));

        Author a6 = authorRepository.save(new Author("Elena Ferrante",
                "Italian",
                "Pseudonymous Italian author whose Neapolitan Novels series became a global " +
                "literary phenomenon. Her raw, intimate portrayal of female friendship and " +
                "identity across decades captivated millions of readers worldwide."));

        Author a7 = authorRepository.save(new Author("Salman Rushdie",
                "British-Indian",
                "Booker Prize-winning author renowned for postmodern narratives blending history, " +
                "mythology, and magical realism. Midnight's Children, his landmark novel, maps " +
                "India's independence through the life of a supernaturally gifted child."));

        Author a8 = authorRepository.save(new Author("Zadie Smith",
                "British",
                "Critically acclaimed novelist and essayist whose debut White Teeth announced " +
                "a major new voice in British fiction. Her work examines race, identity, and " +
                "multiculturalism with wit, warmth, and intellectual depth."));

        Author a9 = authorRepository.save(new Author("Patrick Rothfuss",
                "American",
                "Fantasy author and creator of the Kingkiller Chronicle series. The Name of " +
                "the Wind introduced Kvothe, a legendary figure recounting his own extraordinary " +
                "life, winning widespread acclaim for its lyrical prose and intricate world-building."));

        Author a10 = authorRepository.save(new Author("Yaa Gyasi",
                "Ghanaian-American",
                "Author of the debut novel Homegoing, which traces the descendants of two " +
                "half-sisters across three centuries and two continents, exploring the lasting " +
                "legacy of slavery. Her second novel Transcendent Kingdom won multiple awards."));

        // ============================================================
        //  10 Books  (one per author)
        // ============================================================
        bookRepository.save(new Book("The Road",
                "978-0-307-38789-9", "Post-Apocalyptic Fiction", 2006, a1));

        bookRepository.save(new Book("The Secret History",
                "978-0-14-017332-1", "Literary Thriller", 1992, a2));

        bookRepository.save(new Book("The Kite Runner",
                "978-1-59448-000-3", "Historical Fiction", 2003, a3));

        bookRepository.save(new Book("Wolf Hall",
                "978-0-8050-8068-6", "Historical Fiction", 2009, a4));

        bookRepository.save(new Book("The Underground Railroad",
                "978-0-385-54236-4", "Historical Fiction", 2016, a5));

        bookRepository.save(new Book("My Brilliant Friend",
                "978-1-60945-088-2", "Literary Fiction", 2011, a6));

        bookRepository.save(new Book("Midnight's Children",
                "978-0-14-310582-2", "Magical Realism", 1981, a7));

        bookRepository.save(new Book("White Teeth",
                "978-0-375-72557-2", "Literary Fiction", 2000, a8));

        bookRepository.save(new Book("The Name of the Wind",
                "978-0-7564-0407-9", "Fantasy", 2007, a9));

        bookRepository.save(new Book("Homegoing",
                "978-1-101-97123-2", "Historical Fiction", 2016, a10));

        System.out.println("✅ Sample data loaded: 10 Authors and 10 Books");
    }
}