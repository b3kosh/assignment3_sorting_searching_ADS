public class Main {
    public static void main(String[] args) {
        Experiment experiment = new Experiment();

        System.out.println("Запуск анализа алгоритмов...");
        System.out.println("==============================");

        experiment.runAllExperiments();

        System.out.println("==============================");
        System.out.println("Эксперименты завершены.");
    }
}