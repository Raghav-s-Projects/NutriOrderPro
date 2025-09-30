public class NutritionAdvisor {
    public static void giveAdvice(double cal, double protein, double carbs, double fat) {
        System.out.println("\n--- Health Tips ---");
        if (cal > 800) System.out.println("⚠️ High calorie intake. Consider lighter options next time.");
        if (protein < 20) System.out.println("💪 Low protein. Add more protein-rich foods.");
        if (carbs > 100) System.out.println("🍞 High carbs. Watch your sugar and starch intake.");
        if (fat > 30) System.out.println("🧈 High fat. Choose leaner meals.");
        if (cal < 500 && protein > 25) System.out.println("✅ Balanced and healthy choice!");
    }
}