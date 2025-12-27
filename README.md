# Single Layer Language Classifier

A simple language classifier that uses a single-layer perceptron to identify whether a text is written in English, Spanish, German, or Polish. It works by analyzing letter frequency patterns - turns out different languages use letters at different rates, and that's enough to tell them apart.

## What's a Perceptron?

A perceptron is basically the simplest kind of neural network you can build. Think of it like this: you have a bunch of inputs (in our case, 26 numbers representing how often each letter appears), and you want to get an output (which of 4 languages it is).

The perceptron does this by:
1. Taking each input and multiplying it by a weight (a number that gets learned)
2. Adding up all those weighted inputs plus a bias term
3. That sum becomes the output

For multi-class classification like we're doing, we actually have 4 separate perceptrons - one for each language. Each one outputs a score, and whichever has the highest score wins.

## How It Works

The training process is pretty straightforward:

1. **Feature extraction**: Convert text into a 26-dimensional vector where each element is the normalized frequency of letters a-z. So if a text has 10% 'e's, that's 0.1 in the vector.

2. **Forward pass**: For each language class, compute `output = sum(weight[i] * input[i]) + bias`. This gives us 4 scores.

3. **Loss calculation**: We use mean squared error (MSE). The target is a one-hot vector like [1, 0, 0, 0] for English, [0, 1, 0, 0] for Spanish, etc.

4. **Backward pass**: Calculate gradients and update weights using gradient descent. The update rule is:
   - `weight[i][j] = weight[i][j] - learning_rate * gradient[i] * input[j]`
   - `bias[i] = bias[i] - learning_rate * gradient[i]`

5. **Repeat**: Do this for many epochs (passes through the training data) until the model converges.

## The Math

The loss function is:
```
L = 1/2 * (predicted - target)²
```

The derivative with respect to the output is:
```
dL/doutput = predicted - target
```

And the gradient with respect to weights:
```
dL/dw_ij = (predicted[i] - target[i]) * input[j]
```

That's it. No activation functions, no hidden layers - just linear combinations and gradient descent.

## Project Structure

```
src/linearNeuron/
├── Main.java                 - Entry point, trains and evaluates the model
├── SingleLayerNetwork.java   - The perceptron implementation
├── CSVReader.java            - Reads training/test data from CSV files
├── Vector.java               - Simple data structure for input-target pairs
└── textToFrequency.java      - Converts text to letter frequency vectors

data/
├── lang.train.csv            - Training data
└── lang.test.csv             - Test data
```

## Running It

Make sure you have Java installed, then:

```bash
# Compile
javac -d out/production/SingleLayerLanguageClassifier src/linearNeuron/*.java

# Run
java -cp out/production/SingleLayerLanguageClassifier linearNeuron.Main
```

The program will:
- Load training data from `data/lang.train.csv`
- Train for 500 epochs with learning rate 0.01
- Evaluate on test data and print accuracy
- Show a confusion matrix and per-class metrics (precision, recall, F1)

## Data Format

The CSV files should have two columns:
- First column: Language name (English, Spanish, German, or Polish)
- Second column: Text sample

Example:
```
English,"The quick brown fox jumps over the lazy dog"
Spanish,"El zorro marrón rápido salta sobre el perro perezoso"
```

## Why This Works

Different languages have different letter distributions. For example:
- English uses 'e' and 't' a lot
- Spanish has more 'a' and 'o'
- German has 'e', 'n', 'r' frequently
- Polish has unique characters (though we're only using a-z here)

The perceptron learns these patterns by adjusting weights during training. After enough iterations, it can recognize which language a text belongs to just by looking at letter frequencies.

## Limitations

This is a very simple model. It won't work well for:
- Short texts (not enough letters to get reliable frequency estimates)
- Texts with lots of numbers or special characters (we strip those out)
- Languages with similar letter distributions
- Mixed-language texts

But for longer texts in these four languages, it actually does pretty well!

## Performance

Typical results on the test set:
- Accuracy: Usually around 85-95% depending on the data
- The confusion matrix shows which languages get confused with each other
- Per-class metrics help identify if the model is biased toward certain languages

