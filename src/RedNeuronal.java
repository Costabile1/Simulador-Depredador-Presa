import java.util.Random;

public class RedNeuronal {

    private int inputSize;
    private int hiddenSize;
    private int outputSize;

    private double[][] wInputHidden;
    private double[][] wHiddenOutput;
    private double[] biasHidden;
    private double[] biasOutput;
    public double[] lastHidden;


    private Random rnd = new Random();

    public RedNeuronal(int inputSize, int hiddenSize, int outputSize) {
        this.inputSize = inputSize;
        this.hiddenSize = hiddenSize;
        this.outputSize = outputSize;

        wInputHidden = new double[inputSize][hiddenSize];
        wHiddenOutput = new double[hiddenSize][outputSize];
        biasHidden = new double[hiddenSize];
        biasOutput = new double[outputSize];

        initPesos();
    }

    private void initPesos() {
        for (int i = 0; i < inputSize; i++)
            for (int j = 0; j < hiddenSize; j++)
                wInputHidden[i][j] = rnd.nextGaussian() * 0.1;

        for (int i = 0; i < hiddenSize; i++)
            for (int j = 0; j < outputSize; j++)
                wHiddenOutput[i][j] = rnd.nextGaussian() * 0.1;
    }

    // --------------------
    // FORWARD
    // --------------------
    public double[] decidir(double[] inputs) {
        double[] hidden = new double[hiddenSize];
        double[] outputs = new double[outputSize];

        // Capa oculta
        for (int j = 0; j < hiddenSize; j++) {
            double sum = biasHidden[j];
            for (int i = 0; i < inputSize; i++)
                sum += inputs[i] * wInputHidden[i][j];
            hidden[j] = tanh(sum);
        }

        // Capa salida
        for (int k = 0; k < outputSize; k++) {
            double sum = biasOutput[k];
            for (int j = 0; j < hiddenSize; j++)
                sum += hidden[j] * wHiddenOutput[j][k];
            outputs[k] = sum; // sin activación
        }

        lastHidden = hidden;

        return softmax(outputs);
    }

    // --------------------
    // ACTIVACIONES
    // --------------------
    private double tanh(double x) {
        return Math.tanh(x);
    }

    private double[] softmax(double[] x) {
        double max = Double.NEGATIVE_INFINITY;
        for (double v : x) max = Math.max(max, v);

        double sum = 0;
        double[] out = new double[x.length];
        for (int i = 0; i < x.length; i++) {
            out[i] = Math.exp(x[i] - max);
            sum += out[i];
        }
        for (int i = 0; i < x.length; i++)
            out[i] /= sum;

        return out;
    }

    public void aprender(double[] inputs,double[] hidden,int action,double reward,double learningRate) {
        // Ajustar pesos hidden → output
        for (int j = 0; j < hiddenSize; j++) {
            wHiddenOutput[j][action] += learningRate * reward * hidden[j];
        }

        // Ajustar pesos input → hidden
        for (int i = 0; i < inputSize; i++) {
            for (int j = 0; j < hiddenSize; j++) {
                wInputHidden[i][j] += learningRate * reward * inputs[i];
            }
        }
    }

}
