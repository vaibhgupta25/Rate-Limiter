import Enums.UserType;
import Service.RateLimiterService;
import factory.UserFactory;
import model.User;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws InterruptedException {
    UserFactory userFactory = new UserFactory();
    User user = userFactory.createUser("Vaibhav", UserType.SILVER);

    RateLimiterService service = new RateLimiterService();
    long now = System.currentTimeMillis() / 1000;
    for (int i = 0; i < 10; i++) {
        boolean allowed = service.allowRequest(user);
        System.out.println("Request " + i + " -> " + allowed);

        Thread.sleep(200); // 300 ms gap
    }

    System.out.println(System.currentTimeMillis() / 1000 - now);
}
