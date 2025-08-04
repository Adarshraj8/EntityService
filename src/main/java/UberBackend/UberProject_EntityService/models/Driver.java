package UberBackend.UberProject_EntityService.models;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Driver extends BaseModel{

	private String name;
	@Column(nullable = false,unique = true)
	private String licenseNumber;
	
	private String phoneNumber;
	@OneToOne(mappedBy = "driver",cascade = CascadeType.ALL)
    private Car car;
	@Enumerated(EnumType.STRING)
	@Column(name = "driver_approval_status")
	private DriverApprovalStatus driverApprovalStatus;
	@OneToOne
	private ExactLocation lastKnownLocation;
	
	@OneToOne
	private ExactLocation home;
	
	private String activeCity;
	
	private String aadharCard;
	
	@DecimalMin(value = "0.00",message = "Rating must be greater than or equal to 0.00")
	@DecimalMax(value = "5.00",message = "Rating must be less than or equal to 5.00")
	private Double rating;
	
	private boolean isAvailable;
	//1:n driver has many booking or booking belong to driver
	@OneToMany(mappedBy ="driver",fetch = FetchType.LAZY)
	@Fetch(FetchMode.SUBSELECT)
	@JsonIgnore
	List<Booking> bookings = new ArrayList<>();
}
//This tells Hibernate:Load all drivers with one query, and When bookings is accessed, fetch all bookings in a subselect instead of N separate queries.
