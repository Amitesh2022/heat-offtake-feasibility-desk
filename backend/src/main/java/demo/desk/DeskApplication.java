package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Canal district return-loop study","Heat network team","District network","Proposed","STUDY-NET-06",LocalDate.now().plusDays(2),"Compare source profile to winter network demand and note assumptions.",1400));
  repo.insert("2",new DeskRecord.Input("Public pool daytime load","Public estates","Public building","Screening","STUDY-POOL-02",LocalDate.now().plusDays(6),"Check opening hours and the weekend demand profile.",650));
  repo.insert("3",new DeskRecord.Input("Industrial wash-water preheat","Partner studies","Industrial site","Shortlisted","STUDY-WASH-05",LocalDate.now().plusDays(10),"Partner will validate wash-water demand and the seasonal production schedule.",280));
  repo.insert("4",new DeskRecord.Input("North district low-temperature loop","Heat network team","District network","Proposed","STUDY-NET-12",LocalDate.now().plusDays(14),"Ask for annual demand and return temperature ranges.",2100));
  repo.insert("5",new DeskRecord.Input("Campus sports building","Public estates","Public building","Screening","STUDY-POOL-07",LocalDate.now().plusDays(18),"Map the school calendar against demand estimates.",420));
  repo.insert("6",new DeskRecord.Input("Warehouse washdown demand","Partner studies","Industrial site","Shortlisted","STUDY-WASH-15",LocalDate.now().plusDays(22),"Partner will verify washdown shifts and report summer demand limitations.",320));
  }};
 }
}
