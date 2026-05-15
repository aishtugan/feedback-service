package feedbackservice;

public class FeedbackRequest {
    private Integer rating;
    private String feedback;
    private String customer;
    private String product;
    private String vendor;

    public Integer getRating() {
        return rating;
    }

    public String getFeedback() {
        return feedback;
    }

    public String getCustomer() {
        return customer;
    }

    public String getProduct() {
        return product;
    }

    public String getVendor() {
        return vendor;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public Feedback toFeedback() {
        return new Feedback(rating, feedback, customer, product, vendor);
    }
}
