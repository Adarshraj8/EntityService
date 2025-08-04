package UberBackend.UberProject_EntityService.models;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Index;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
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
//@Table( indexes = {
//	@Index(columnList = "driver_id")
//})
public class Booking extends BaseModel {

    
    @Enumerated(EnumType.STRING)
   
    @Column(name = "booking_status", nullable = false)
    private BookingStatus bookingStatus;
    
    @Temporal(value = TemporalType.TIMESTAMP)
    private Date startTime;

    @Temporal(value = TemporalType.TIMESTAMP)
    private Date endTime;

    private Long totalDistance;
    
    @ManyToOne(fetch = FetchType.LAZY)
    private Driver driver;//booking has one driver
   // A driver completes one booking, then picks up another ride.
    // A ride (Booking) is always assigned to a single Driver.
    @ManyToOne(fetch = FetchType.LAZY)
    private Passenger passenger;
   // A user (Passenger) books multiple rides over different days.
    //Each ride (Booking) is linked to a single Passenger.
    @OneToOne(cascade = CascadeType.ALL)
    private ExactLocation startLocation;
    @OneToOne(cascade = CascadeType.ALL)
    private ExactLocation endLocation;
}
