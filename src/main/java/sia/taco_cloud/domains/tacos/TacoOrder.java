package sia.taco_cloud.domains.tacos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import sia.taco_cloud.domains.users.User;

import java.util.ArrayList;
import java.util.List;

@Data
public class TacoOrder {
    @NotNull
    private User user;

    @Size(min = 1, message = "You must have at least 1 taco to order")
    private List<Taco> tacos = new ArrayList<>();

    public void addTaco(Taco taco) {
        this.tacos.add(taco);
    }
}
