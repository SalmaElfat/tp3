package dao;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component("daoApi")
@Profile("dev")
public class DaoApi implements IDao{
    @Override
    public double getValue() {
        System.out.println("Version de dev");
        return 220.0;
    }
}
