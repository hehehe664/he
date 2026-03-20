//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    // 定义水果单价常量（便于后续修改）
    private static final double APPLE_PRICE = 8.0;       // 苹果8元/斤
    private static final double STRAWBERRY_PRICE = 13.0; // 草莓13元/斤
    private static final double MANGO_PRICE = 20.0;      // 芒果20元/斤
    private static final double STRAWBERRY_DISCOUNT = 0.8; // 草莓8折
    private static final double FULL_REDUCTION_THRESHOLD = 100.0; // 满减阈值
    private static final double FULL_REDUCTION_AMOUNT = 10.0;     // 满减金额

    /**
     * 1. 计算顾客A的总价（苹果 + 草莓）
     * @param appleWeight 苹果斤数（≥0）
     * @param strawberryWeight 草莓斤数（≥0）
     * @return 总价
     */
    public static double calculatePriceA(int appleWeight, int strawberryWeight) {
        // 校验输入合法性（非负整数）
        validateWeight(appleWeight);
        validateWeight(strawberryWeight);
        // 计算总价：苹果总价 + 草莓总价
        return appleWeight * APPLE_PRICE + strawberryWeight * STRAWBERRY_PRICE;
    }

    /**
     * 2. 计算顾客B的总价（苹果 + 草莓 + 芒果）
     * @param appleWeight 苹果斤数
     * @param strawberryWeight 草莓斤数
     * @param mangoWeight 芒果斤数
     * @return 总价
     */
    public static double calculatePriceB(int appleWeight, int strawberryWeight, int mangoWeight) {
        validateWeight(appleWeight);
        validateWeight(strawberryWeight);
        validateWeight(mangoWeight);
        // 基础总价 = A的总价 + 芒果总价
        return calculatePriceA(appleWeight, strawberryWeight) + mangoWeight * MANGO_PRICE;
    }

    /**
     * 3. 计算顾客C的总价（含草莓8折）
     * @param appleWeight 苹果斤数
     * @param strawberryWeight 草莓斤数
     * @param mangoWeight 芒果斤数
     * @return 总价
     */
    public static double calculatePriceC(int appleWeight, int strawberryWeight, int mangoWeight) {
        validateWeight(appleWeight);
        validateWeight(strawberryWeight);
        validateWeight(mangoWeight);
        // 苹果总价 + 草莓折后价 + 芒果总价
        double appleTotal = appleWeight * APPLE_PRICE;
        double strawberryTotal = strawberryWeight * STRAWBERRY_PRICE * STRAWBERRY_DISCOUNT;
        double mangoTotal = mangoWeight * MANGO_PRICE;
        return appleTotal + strawberryTotal + mangoTotal;
    }

    /**
     * 4. 计算顾客D的总价（含草莓8折 + 满100减10）
     * @param appleWeight 苹果斤数
     * @param strawberryWeight 草莓斤数
     * @param mangoWeight 芒果斤数
     * @return 最终总价
     */
    public static double calculatePriceD(int appleWeight, int strawberryWeight, int mangoWeight) {
        // 先计算折后总价（复用C的逻辑）
        double discountTotal = calculatePriceC(appleWeight, strawberryWeight, mangoWeight);
        // 满减规则：满100减10，不满则不减免
        return discountTotal >= FULL_REDUCTION_THRESHOLD
                ? discountTotal - FULL_REDUCTION_AMOUNT
                : discountTotal;
    }

    /**
     * 辅助方法：校验水果斤数是否为非负整数
     * @param weight 斤数
     */
    private static void validateWeight(int weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("水果斤数不能为负数！当前输入：" + weight);
        }
    }
    public static void main(String[] args) {
        // 测试场景1：顾客A买2斤苹果+3斤草莓 → 2*8 + 3*13 = 16+39=55
        System.out.println("顾客A总价：" + calculatePriceA(2, 3)); // 输出55.0

        // 测试场景2：顾客B买2斤苹果+3斤草莓+1斤芒果 → 55 + 1*20=75
        System.out.println("顾客B总价：" + calculatePriceB(2, 3, 1)); // 输出75.0

        // 测试场景3：顾客C买2斤苹果+3斤草莓+1斤芒果 → 16 + 3*13*0.8 +20 = 16+31.2+20=67.2
        System.out.println("顾客C总价：" + calculatePriceC(2, 3, 1)); // 输出67.2

        // 测试场景4：顾客D买5斤苹果+5斤草莓+2斤芒果 → 先算折后价：5*8 +5*13*0.8 +2*20 =40+52+40=132 → 满100减10 → 122
        System.out.println("顾客D总价：" + calculatePriceD(5, 5, 2)); // 输出122.0

        // 测试场景5：顾客D买的金额不满100 → 折后价80 → 最终80
        System.out.println("顾客D总价（不满100）：" + calculatePriceD(1, 1, 1)); // 输出8+10.4+20=38.4
    }

}