package lab2;
import java.util.Random;
import java.util.Arrays;


public class Network {

    private double[][] weights_Input_Hidden;
    private double[][] weights_Hidden_Output;
    private double[] hiddenLayerBiases;
    private double[] outputLayerBiases;

    private void initializeWeights() {
        Random rand = new Random();
        for (int i = 0; i < weights_Input_Hidden.length; i++) {
            for (int j = 0; j < weights_Input_Hidden[i].length; j++) {
                weights_Input_Hidden[i][j] = rand.nextInt(1,4);
                System.out.println("weights_Input_Hidden[" + i + "][" + j + "] = " + weights_Input_Hidden[i][j]);
            }
        }
        for (int i = 0; i < weights_Hidden_Output.length; i++) {
            for (int j = 0; j < weights_Hidden_Output[i].length; j++) {
                weights_Hidden_Output[i][j] = rand.nextInt(1,4);
                System.out.println("weights_Hidden_Output[" + i + "][" + j + "] = " + weights_Hidden_Output[i][j]);
            }
        }
    }

    public Network(int inputSize, int hiddenSize, int outputSize) {
        // Initialize weights and biases for the network
        weights_Input_Hidden = new double[hiddenSize][inputSize]; //3 на 3
        weights_Hidden_Output = new double[hiddenSize][outputSize];   //3 по 2
        
        hiddenLayerBiases = new double[hiddenSize];
        outputLayerBiases = new double[outputSize];

        initializeWeights();
    }

    public double sigmoid(double x) {
        return 1 / (1 + Math.exp(-x));
    }
    public double sigmoidDerivative(double x) {
        return x * (1 - x);
    }

    public double[] forwardPass(double[] inputs) {
        // Calculate hidden layer activations
        double[] hiddenLayerActivations = new double[weights_Input_Hidden.length];
        for (int i = 0; i < hiddenLayerActivations.length; i++) {
            for (int j = 0; j < inputs.length; j++) {
                hiddenLayerActivations[i] += weights_Input_Hidden[i][j] * inputs[j];
            }
            hiddenLayerBiases[i] = sigmoid(hiddenLayerActivations[i]);
            //System.out.println("Hidden Layer Activation " + i + ": " + hiddenLayerBiases[i]);
        }
        double[] outputLayerActivations = new double[weights_Hidden_Output[0].length];
        for (int i = 0; i < outputLayerActivations.length; i++) {
            for (int j = 0; j < hiddenLayerActivations.length; j++) {
                outputLayerActivations[i] += weights_Hidden_Output[j][i] * hiddenLayerActivations[j];
            }
            outputLayerBiases[i] = sigmoid(outputLayerActivations[i]);
            //System.out.println("Output Layer Activation " + i + ": " + outputLayerBiases[i]);
        }
        return outputLayerBiases;
    }
    /*
    public double[] forwardPass(double[] inputs) {
        // Calculate hidden layer activations
        //double[] hiddenLayerActivations = new double[weights_Input_Hidden.length];
        for (int i = 0; i < hiddenLayerBiases.length; i++) {
            //double sum = hiddenLayerBiases[i];
            for (int j = 0; j < inputs.length; j++) {
                //sum += weights_Input_Hidden[i][j] * inputs[j];
                hiddenLayerBiases[i] += weights_Input_Hidden[i][j] * inputs[j];
            }
            //hiddenLayerActivations[i] = sigmoid(sum);
            hiddenLayerBiases[i] = sigmoid(hiddenLayerBiases[i]);
        }
        // Calculate output layer activations
        for (int i = 0; i < outputLayerBiases.length; i++) {
            //double sum = outputLayerBiases[i];
            outputLayerBiases[i] = 0; // Reset the output layer bias for this neuron
            for (int j = 0; j < hiddenLayerBiases.length; j++) {
                //sum += weights_Hidden_Output[j][i] * hiddenLayerActivations[j];
                outputLayerBiases[i] += weights_Hidden_Output[j][i] * hiddenLayerBiases[j];
            }
            //outputLayerActivations[i] = sigmoid(sum);
            outputLayerBiases[i] = sigmoid(outputLayerBiases[i]);
        }
        return outputLayerBiases;
    }

*/
/*    
public void backwardPass(double[] inputs, double[] y, double learningRate) {
        //calculate output layer error
        double outputError = y[0] - outputLayerBiases[0];
        double outputDelta = outputError * sigmoidDerivative(outputLayerBiases[0]);

        double hiddenError = outputDelta * weights_Hidden_Output[][0];
        double hiddenDelta = hiddenError * sigmoidDerivative(hiddenLayerBiases[0]);

        weights_Hidden_Output[0][0] += learningRate * outputDelta * hiddenLayerBiases[0];
        weights_Input_Hidden[0][0] += learningRate * hiddenDelta * inputs[0];

        hiddenLayerBiases[0] += learningRate * hiddenDelta;
        outputLayerBiases[0] += learningRate * outputDelta;
    }
*/
/*    
public void  train(double[][] trainingInputs, double[][] trainingOutputs, int epochs, double learningRate) {
        for (int epoch = 0; epoch < epochs; epoch++) {
            
            //double[] output = forwardPass(trainingInputs[epoch % trainingInputs.length]);
            double[] output = forwardPass(trainingInputs[epoch % trainingInputs.length]);

            backwardPass(trainingInputs[epoch % trainingInputs.length], trainingOutputs[epoch % trainingOutputs.length], learningRate);
            System.out.println("Epoch " + epoch + ": Output = " + outputLayerBiases[0] + ", " + outputLayerBiases[1]);

            if (epoch % 10 == 0) {
                double loss = 0;
                for (int i = 0; i < trainingOutputs[0].length; i++) {
                    loss += Math.pow(trainingOutputs[epoch % trainingOutputs.length][i] - outputLayerBiases[i], 2);
                }
                System.out.println("Epoch " + epoch + ": Loss = " + loss);
            }
        }
    }
*/
    private static double[][] generateTrainingData(int numSamples) {
        Random rand = new Random();

        double[][] trainingInputs = new double[numSamples][5];
        double sumd1 = 0;
        
        trainingInputs[0] = new double[]{1, 2, 3, (trainingInputs[0][0] * trainingInputs[0][0] - trainingInputs[0][1] * trainingInputs[0][1] + trainingInputs[0][2] * trainingInputs[0][2]), 0};
        sumd1 += trainingInputs[0][3];

        int[] base = {1, 2, 3};
        for (int i = 1; i < numSamples; i++) {
            
            trainingInputs[i][0] = base[0] + rand.nextInt(1,3);; // Розкид значень в межах 1-2
            trainingInputs[i][1] = base[1] + rand.nextInt(1,3); 
            trainingInputs[i][2] = base[2] + rand.nextInt(1,3); 
                
            double d1 = Math.pow(trainingInputs[i][0], 2) - Math.pow(trainingInputs[i][1], 2) + Math.pow(trainingInputs[i][2], 2);  //функція
            trainingInputs[i][3] = d1;
                
            //System.out.println("Input: " + trainingInputs[i][0] + ", " + trainingInputs[i][1] + ", " + trainingInputs[i][2]);
            sumd1 += d1;
        }

        double averageD1 = sumd1 / numSamples;
        for (int i = 0; i < numSamples; i++) {
            if (averageD1 > trainingInputs[i][3]) trainingInputs[i][4] = 1;
            else trainingInputs[i][4] = 0;
        }
        return trainingInputs;
    }
    private static double normalizeValue(double value, double min, double max) {
            return (value - min) / (max - min);
        }
    private static void normalizeData(double[][] data, double minX, double maxX) {
        for (double[] row : data) {
            for (int j = 0; j < 3; j++) {
                row[j] = normalizeValue(row[j], minX, maxX);
            }
        }
        /*
        find highest, lowest each column? 
        */
    }
    private static void printData(double[][] data) {
        System.out.printf("%-8s %-8s %-8s %-10s %-8s%n", "Input1", "Input2", "Input3", "Output1", "Output2");
        double sumd1 = 0;

        for (double[] row : data) {
            //system out
            System.out.printf("%-8.2f %-8.2f %-8.2f %-10.2f %-8.0f%n", row[0], row[1], row[2], row[3], row[4]);
            sumd1 += row[3];
        }

        //count avg
        double avgd1 = sumd1 / data.length;
        System.out.printf("Average of Output1 (d1): %.2f%n", avgd1);
        //print avg
    }

    public static void main(String[] args) {
        //Network network = new Network(3, 3, 2);
        
        double[][] data = generateTrainingData(50);
        //next print dataset

        //Random rand = new Random();
        System.out.println("Training Data:");
        printData(data);
        normalizeData(data, 1, 5);
        System.out.println("\nNormalized Training Data:");
        printData(data);

        /*
        split data into training and testing sets
        80% training, 20% testing - later implement for different sizes
        */
    
int trainSize = (int) (data.length * 0.8);
int testSize = data.length - trainSize;

//making copies
double[][] trainingData = Arrays.copyOfRange(data, 0, trainSize);
double[][] testingData = Arrays.copyOfRange(data, trainSize, data.length);

//starting training
        Network network = new Network(3, 3, 2);

        for(int epoch = 0; epoch < 10; epoch++) {
            for (double[] sample : trainingData) {
                network.forwardPass(new double[] {sample[0], sample[1], sample[2]}); // Forward pass with the first three inputs
            }
        }
                System.out.println("Finish");

        

/*
        int[] base = {1, 2, 3};
        for (int i = 0; i < 50; i++) {

            double[][] inputs = new double[50][3];

            for (int j = 0; j < 3; j++)
                inputs[i][j] = base[j] + rand.nextInt(1,3);; // Add small random noise
            System.out.println("Input: " + inputs[i][0] + ", " + inputs[i][1] + ", " + inputs[i][2]);}

        
            //double[] outputs = network.forwardPass(new double[]{1.0, 2.0, 3.0});
            double[] outputs = network.forwardPass(inputs);
        System.out.println("Output: " + outputs[0] + ", " + outputs[1]);
        }
*/

    }
}
