package feedbackservice;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
public class FeedbackController {
    private final FeedbackRepository repository;

    public FeedbackController(FeedbackRepository repository) {
        this.repository = repository;
    }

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
    public ResponseEntity<List<Feedback>> getFeedbacks() {
        Sort sort = Sort.by(Sort.Order.desc("id"));
        List<Feedback> emptyArray = List.of();
        List<Feedback> feedbacks = repository.findAll(sort);
        if (feedbacks.isEmpty()) {
            return ResponseEntity.ok(emptyArray);
        }
        return ResponseEntity.ok(feedbacks);
    }
}
