package academy.level3.m3_1_architecture;

public class UsersRepository extends Repository<User> {
    @Override
    protected String validate(User user) {
        return user.email().contains("@") ? null : "Invalid email: " + user.email();
    }
}
