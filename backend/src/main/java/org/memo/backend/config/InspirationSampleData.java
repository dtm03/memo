package org.memo.backend.config;

import jakarta.annotation.PostConstruct;
import org.memo.backend.database.CreatorRepository;
import org.memo.backend.database.MemoRepository;
import org.memo.backend.database.UserRepository;
import org.memo.backend.model.Creator;
import org.memo.backend.model.Memo;
import org.memo.backend.model.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

/**
 * Seeds a few public memos from distinct users for the Inspiration tab (local dev).
 */
@Component
public class InspirationSampleData {

    private final MemoRepository memoRepository;
    private final UserRepository userRepository;
    private final CreatorRepository creatorRepository;

    public InspirationSampleData(
            MemoRepository memoRepository,
            UserRepository userRepository,
            CreatorRepository creatorRepository) {
        this.memoRepository = memoRepository;
        this.userRepository = userRepository;
        this.creatorRepository = creatorRepository;
    }

    @PostConstruct
    void seedIfEmpty() {
        if (memoRepository.count() > 0) {
            return;
        }

        List<SampleMemo> samples = List.of(
                new SampleMemo(
                        "So we beat on, boats against the current, borne back ceaselessly into the past.",
                        467677285L,
                        "https://www.amazon.com/s?k=great+gatsby",
                        "F. Scott Fitzgerald"),
                new SampleMemo(
                        "It is our choices that show what we truly are, far more than our abilities.",
                        256383922L,
                        "https://www.amazon.com/s?k=harry+potter",
                        "J.K. Rowling"),
                new SampleMemo(
                        "Why do we fall? So we can learn to pick ourselves up.",
                        271571686L,
                        "https://www.amazon.com/s?k=dark+knight",
                        "Christopher Nolan"));

        for (SampleMemo sample : samples) {
            User user = userRepository.save(new User());
            Memo memo = new Memo();
            memo.setUser(user);
            memo.setOwner(user);
            memo.setQuote(sample.quote());
            memo.setIsVisible(true);
            memo.setMediaId(sample.mediaId());
            memo.setLink(sample.link());
            memo.setCreators(Set.of(creator(sample.creatorName())));
            memoRepository.save(memo);
        }
    }

    private Creator creator(String name) {
        return creatorRepository.findByName(name).orElseGet(() -> {
            Creator c = new Creator();
            c.setName(name);
            return creatorRepository.save(c);
        });
    }

    private record SampleMemo(String quote, long mediaId, String link, String creatorName) {}
}