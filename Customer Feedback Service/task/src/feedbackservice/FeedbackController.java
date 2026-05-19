package feedbackservice;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
public class FeedbackController {
    private final FeedbackRepository repository;

    public FeedbackController(FeedbackRepository repository) {
        this.repository = repository;
    }

    public record FeedbackPageResponse(
        @JsonProperty("total_documents")
        long totalDocuments,

        @JsonProperty("is_first_page")
        boolean isFirstPage,

        @JsonProperty("is_last_page")
        boolean isLastPage,

        List<Feedback> documents
    ) {}

    @PostMapping("/feedback")
    public ResponseEntity<Void> createFeedback(@RequestBody FeedbackRequest request) {
        Feedback saved = repository.save(request.toFeedback());
        URI location = URI.create("/feedback/" + saved.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/feedback/{id}")
    public ResponseEntity<Feedback> getFeedbackById(@PathVariable String id) {
        Optional<Feedback> feedback = repository.findById(id);
        if (feedback.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(feedback.get());
    }

    @GetMapping("/feedback")
    public ResponseEntity<FeedbackPageResponse> getFeedbacks(@RequestParam(defaultValue = "1") int page,
                                                     @RequestParam(defaultValue = "10") int perPage,
                                                     @RequestParam(required = false) Integer rating,
                                                     @RequestParam(required = false) String customer,
                                                     @RequestParam(required = false) String product,
                                                     @RequestParam(required = false) String vendor) {

        if (page < 1) {page = 1;}
        if (perPage < 5 || perPage > 20) {perPage = 10;}

        Feedback exampleFeedback = new Feedback(rating, null, customer, product, vendor);
        ExampleMatcher matcher = ExampleMatcher.matchingAll()
                .withIgnoreNullValues()
                .withIgnorePaths("id", "feedback");

        Example<Feedback> example = Example.of(exampleFeedback, matcher);

        Pageable pageable = PageRequest.of(page - 1, perPage, Sort.by(Sort.Order.desc("id")));

        Page<Feedback> feedbackPage = repository.findAll(example, pageable);

        FeedbackPageResponse response = new FeedbackPageResponse(
            feedbackPage.getTotalElements(),
            feedbackPage.isFirst(),
            feedbackPage.isLast(),
            feedbackPage.getContent()
        );

        return ResponseEntity.ok(response);

    }
}
