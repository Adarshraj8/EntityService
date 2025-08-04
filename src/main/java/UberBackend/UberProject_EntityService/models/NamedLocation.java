package UberBackend.UberProject_EntityService.models;

import javax.persistence.Entity;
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
public class NamedLocation extends BaseModel{

	@OneToOne
	private ExactLocation exactLocation;
	
	private String name;
	
	private String zipCode;
	
	private String city;
	
	private String country;
	
	private String state;
	
	
}
