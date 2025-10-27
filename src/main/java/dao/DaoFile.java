package dao;


import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Profile;


@Component("daoFile")
@Profile("dev")
public class DaoFile implements IDao {
    @Override
    public double getValue() {
        System.out.println("Version de développement");
        return 180.0;
    }
}
