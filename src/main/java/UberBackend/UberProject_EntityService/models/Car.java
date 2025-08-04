package UberBackend.UberProject_EntityService.models;

import org.hibernate.annotations.ManyToAny;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Car extends BaseModel{

	@Column(unique = true,nullable = false)
	private String plateNumber;
	
	@ManyToOne
	private Color color;
	private String brand;
	
	private String model;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "car_type")
	private CarType carType;

	
	@OneToOne
	private Driver driver;
}
