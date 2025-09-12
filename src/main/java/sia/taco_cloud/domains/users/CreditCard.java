package sia.taco_cloud.domains.users;

import lombok.Data;

@Data
public class CreditCard {
    private String number;
    private String expiration;
    private String cvv;
}
