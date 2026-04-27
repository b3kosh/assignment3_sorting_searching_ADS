public class Experiment {
    private Sorter sorter = new Sorter();
    private Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        long start = System.nanoTime();
        if (type.equals("basic")) {
            sorter.basicSort(arr);
        } else {
            sorter.advancedSort(arr);
        }
        return System.nanoTime() - start;
    }


    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        return System.nanoTime() - start;
    }


    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {
            System.out.println("--- РАЗМЕР МАССИВА: " + size + " ---");

            int[] randomArray = sorter.generateRandomArray(size);


            long t1 = measureSortTime(randomArray.clone(), "basic");
            System.out.println("Bubble Sort time: " + t1 + " ns");


            long t2 = measureSortTime(randomArray.clone(), "advanced");
            System.out.println("Heap Sort time: " + t2 + " ns");


            int[] sortedArray = randomArray.clone();
            sorter.advancedSort(sortedArray);
            long t3 = measureSearchTime(sortedArray, sortedArray[size / 2]);
            System.out.println("Binary Search time: " + t3 + " ns");
            System.out.println();
        }
    }
}