package st.assign;

public class OrderService {
    public boolean processOrder(Cart cart, UserValidator validator, int age) {
        if (cart == null || cart.getTotalCount() == 0) {
            return false;
        }
        if (!validator.isValidAge(age)) {
            return false;
        }
        // Dummy processing logic
        return cart.getTotalPrice() > 0;
    }
}