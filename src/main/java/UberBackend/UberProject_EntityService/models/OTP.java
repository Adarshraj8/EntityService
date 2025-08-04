package UberBackend.UberProject_EntityService.models;

import java.util.Random;

import javax.persistence.Entity;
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
public class OTP extends BaseModel {

	private String code;
	
	private String sentToNumber;
	
	public static OTP make(String phoneNumber) {
		Random random = new Random();
		
		Integer code =random.nextInt(9000)+1000;
		
		return OTP.builder().code(code.toString()).sentToNumber(phoneNumber).build();
	}
}
