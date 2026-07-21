// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static void main(String[] args) {
        System.out.println("Start small. Ship something.");
        
        double[] weights = new double[4];
        for (int i = 0; i < weights.length; i++) {
            weights[i] = Math.random();
            //System.out.println("No " + i + " arg " + weights[i]);
        }
        double bias = 0.1;  //w0 bias якщо циклиться
        double theta = 0.5;
        double eta = 0.6;
        
        int[][] X =
           {
           {0, 0, 0, 0}, {0, 0, 0, 1}, {0, 0, 1, 0}, {0, 0, 1, 1},
           {0, 1, 0, 0}, {0, 1, 0, 1}, {0, 1, 1, 0}, {0, 1, 1, 1},
           {1, 0, 0, 0}, {1, 0, 0, 1}, {1, 0, 1, 0}, {1, 0, 1, 1},
           {1, 1, 0, 0}, {1, 1, 0, 1}, {1, 1, 1, 0}, {1, 1, 1, 1}
        };
        int[] t = {0,0,0,0,0,0,0,1,0,1,0,1,0,1,0,1};
        int p = 1;
        //boolean errorFlag;

        while (p < 100) {
            //errorFlag = false;
            System.out.println("Epoch No " + p);
            System.out.println(String.format("%-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s",
                   "w1", "w2", "w3", "w4", "O", "X1", "X2", "X3", "X4", "a", "Y", "T", "n(T-Y)", "dw1", "dw2", "dw3", "dw4"));

            p++;
            int l = 0;
            
            for(int i = 0; i < X.length; i++) { //in range of m
                double sum = 0;
                for(int j = 0; j < weights.length; j++) {
                    sum += weights[j] * X[i][j];
                    //System.out.println("W No " + j + " arg " + weights[j]);
                    //System.out.println("X No " + i + " arg " + X[i][j]);
                    //System.out.println("Sum= " + sum);
                }
                sum += bias;
                int yi;
                if (sum < theta) yi = 0;
                else yi = 1;
                
                //System.out.println("Sum= " + sum + " y=" + yi);
                
                
                double delta = t[i] - yi;
                /*if (delta != 0) {
                    errorFlag = true;
                }*/
                
                double[] delta_w = {0, 0, 0, 0};
                bias += delta;
                //double d_theta = delta * theta;
                for(int j = 0; j < weights.length; j++) {
                    //System.out.println("OLD W No " + j + " arg " + weights[j]);
                    delta_w[j] = eta * delta * X[i][j];
                    weights[j] += delta_w[j];
                    
                    //theta += d_theta;
                    //System.out.println("NEW W No " + j + " arg " + weights[j]);
                }
                System.out.println(String.format("%-5.2f %-5.2f %-5.2f %-5.2f %-5.2f %-5d %-5d %-5d %-5d %-5.2f %-5d %-5d %-5.2f %-5.2f %-5.2f %-5.2f %-5.2f",
                       weights[0], weights[1], weights[2], weights[3], theta, X[i][0], X[i][1], X[i][2], X[i][3], sum, yi, t[i], delta, delta_w[0], delta_w[1], delta_w[2], delta_w[3]));
                       if(yi == t[i]) l+=1;
                       if(l==16) break;
            }
        }
    }
}