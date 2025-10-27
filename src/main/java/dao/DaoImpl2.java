package dao;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Primary
@Repository("dao2")
@Profile("dev")
public class DaoImpl2 implements IDao{
    @Override
    public double getValue() {
        System.out.println("Version de développement");
        return 150.0;
    }
}
