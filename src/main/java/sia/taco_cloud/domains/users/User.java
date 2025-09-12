package sia.taco_cloud.domains.users;

import lombok.Data;

@Data
public class User {
    private String name;
    private Address address;
    private CreditCard creditCard;
}
