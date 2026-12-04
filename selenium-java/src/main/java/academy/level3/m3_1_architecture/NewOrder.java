package academy.level3.m3_1_architecture;

import java.util.List;

public record NewOrder(String customer, String zip, List<OrderLine> products) {}
