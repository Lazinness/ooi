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
import java.util.Formatter;


class Perceptron
{
   private double w0, w1, w2, w3, w4, theta;
   private final double n = 0.2;


   private final int[][] X =
           {
           {0, 0, 0, 0}, {0, 0, 0, 1}, {0, 0, 1, 0}, {0, 0, 1, 1},
           {0, 1, 0, 0}, {0, 1, 0, 1}, {0, 1, 1, 0}, {0, 1, 1, 1},
           {1, 0, 0, 0}, {1, 0, 0, 1}, {1, 0, 1, 0}, {1, 0, 1, 1},
           {1, 1, 0, 0}, {1, 1, 0, 1}, {1, 1, 1, 0}, {1, 1, 1, 1}
   };
   private final int[] T = {0,0,0,0,0,0,0,1,0,1,0,1,0,1,0,1};


   public Perceptron()
   {
       this.w0 = 0.1;
       this.w1 = 0.2;
       this.w2 = 0.3;
       this.w3 = 0.4;
       this.w4 = 0.7;
       this.theta = 0.1;
   }


   public void train()
   {
       boolean flag;
       int count = 0;


       do
       {
           count++;
           System.out.println("\nIteration " + count);
           flag = false;


           System.out.println(String.format("%-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s %-6s",
                   "w1", "w2", "w3", "w4", "θ", "X1", "X2", "X3", "X4", "a", "Y", "T", "n(T-Y)", "dw1", "dw2", "dw3", "dw4", "dθ"));


           for (int i = 0; i < X.length; i++)
           {
               double a = w1 * X[i][0] + w2 * X[i][1] + w3 * X[i][2] + w4 * X[i][3] + w0;
               int Y = (a > theta) ? 1 : 0;
               double d = (Y == T[i]) ? 0 : n * (T[i] - Y);


               if (d != 0) flag = true;


               double dw1 = d * X[i][0];
               double dw2 = d * X[i][1];
               double dw3 = d * X[i][2];
               double dw4 = d * X[i][3];
               double dTheta = d * theta;


               System.out.println(String.format("%-6.3f %-6.3f %-6.3f %-6.3f %-6.3f %-6d %-6d %-6d %-6d %-6.3f %-6d %-6d %-6.3f %-6.3f %-6.3f %-6.3f %-6.3f %-6.3f",
                       w1, w2, w3, w4, theta, X[i][0], X[i][1], X[i][2], X[i][3], a, Y, T[i], d, dw1, dw2, dw3, dw4, dTheta));


               w1 += dw1;
               w2 += dw2;
               w3 += dw3;
               w4 += dw4;
               w0 += d;
               //theta += dTheta;
           }
       } while (flag);
   }

   public static void main(String[] args)
   {
       Perceptron perceptron = new Perceptron();
       perceptron.train();
   }

}



