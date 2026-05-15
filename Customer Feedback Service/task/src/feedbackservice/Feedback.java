package feedbackservice;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "feedback")
public class Feedback {
    @Id
    private String id;
    @Field("rating")
    private Integer rating;
    @Field("feedback")
    private String feedback;
    @Field("customer")
    private String customer;
    @Field("product")
    private String product;
    @Field("vendor")
    private String vendor;


    public Feedback(Integer rating, String feedback, String customer, String product, String vendor) {
        this.id = new ObjectId().toHexString();
        this.rating = rating;
        this.feedback = feedback;
        this.customer = customer;
        this.product = product;
        this.vendor = vendor;
    }

    public String getId() {
        return id;
    }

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

}
