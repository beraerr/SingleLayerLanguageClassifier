package linearNeuron;

public class textToFrequency {
    public double[] textToFrequency(String text) {
        double[] freq = new double[26];
        for (int i = 0; i < text.length(); i++) {
            freq[text.charAt(i) - 'a']++;
        }
        //normalize
        double sum = 0.0;
        for (int i = 0; i < freq.length; i++) {
            sum += freq[i];
        }
        for (int i = 0; i < freq.length; i++) {
            freq[i] /= sum;
        }
        return freq;
    }
}
