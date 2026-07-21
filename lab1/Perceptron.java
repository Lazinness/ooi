/*
class Perceptron
{
    //змінні
    final double learningRate = 0.2; //швидкість навчання
    final double threshold = 0.5; //поріг   

    //функція на вихід

    public static void main(String args[]){ 
        int[][] X = {
            {0, 0, 0, 0}, {0, 0, 0, 1}, {0, 0, 1, 0}, {0, 0, 1, 1},
            {0, 1, 0, 0}, {0, 1, 0, 1}, {0, 1, 1, 0}, {0, 1, 1, 1},
            {1, 0, 0, 0}, {1, 0, 0, 1}, {1, 0, 1, 0}, {1, 0, 1, 1},
            {1, 1, 0, 0}, {1, 1, 0, 1}, {1, 1, 1, 0}, {1, 1, 1, 1}
        };
        int[] T = {0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1};
        
        double[] weights = new double[4]; //ініціалізація ваг
        for (int i = 0; i < weights.length; i++) {
            weights[i] = Math.random(); //випадкові ваги
        }
        int p;
        int epoch = 0;
        //boolean errorFlag = true;
		int l; //кількість правильних відповідей

        do {
            epoch++;
            l = 0;

            //globalError = 0;
            System.out.println("\n Епоха " + p);
            System.out.println(String.format("%-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s",
                   "w1", "w2", "w3", "w4", "O", "X1", "X2", "X3", "X4", "a", "Y", "T", "n(T-Y)", "dw1", "dw2", "dw3", "dw4", "dO"));

            for (p = 0; p < X.length; p++) {
                double a = 0;


            }

        } while (l < X.length && epoch < 100); //поки є помилка або не досягнуто максимуму епох

    }
}
*/
