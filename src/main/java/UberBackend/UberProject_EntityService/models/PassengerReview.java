package UberBackend.UberProject_EntityService.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import javax.persistence.Column;
import javax.persistence.Entity;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class PassengerReview extends Review{

	@Column(nullable = false)
	private String passengerReviewContent;
	@Column(nullable = false)
	private String passengerRating;
}
