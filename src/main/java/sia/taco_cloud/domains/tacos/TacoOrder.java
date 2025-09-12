package sia.taco_cloud.domains.tacos;

import lombok.Data;
import sia.taco_cloud.domains.users.User;

import java.util.ArrayList;
import java.util.List;

@Data
public class TacoOrder {
    private User user;
    private List<Taco> tacos = new ArrayList<>();

    public void addTaco(Taco taco) {
        this.tacos.add(taco);
    }
}
