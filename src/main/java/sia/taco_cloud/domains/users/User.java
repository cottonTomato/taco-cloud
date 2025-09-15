package sia.taco_cloud.domains.users;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class User {
    @NotBlank(message = "Name is required")
    private String name;

    @NotNull
    private Address address;

    @NotNull
    private CreditCard creditCard;
}
