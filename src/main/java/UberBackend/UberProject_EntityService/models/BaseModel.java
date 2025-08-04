package UberBackend.UberProject_EntityService.models;

import java.util.Date;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import lombok.Getter;
import lombok.Setter;

@EntityListeners(AuditingEntityListener.class) 
@MappedSuperclass
@Getter
@Setter
public abstract class BaseModel {
//use abstract class because i dont want anybody to make object of these class
	@Id //this annotation makes the id property a primary key of our table
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Long id;
	
	@Column(nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@CreatedDate//this annotation tell spring that only handle it for object creation
	protected Date createAt;
	
	@Column(nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	@LastModifiedDate//it only set time of object updation
	protected Date updatedAt;
}

