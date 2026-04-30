# Nucleotide Counter

A Java CLI tool that analyzes a DNA sequence and outputs nucleotide counts and GC content.

## Usage

```bash
javac NucleotideCounter.java
java NucleotideCounter <DNA sequence>
```

## Example

```bash
java NucleotideCounter ATGCGTAAGC
```

Output\
A: 3\
T: 2\
G: 3\
C: 2\
GC content: 50.0%\
Sequence is valid
## Features
- Counts each nucleotide (A, T, G, C)
- Calculates GC content
- Validates input and flags invalid characters

## What is GC Content?
GC content is the percentage of a DNA sequence made up of G and C bases.
G-C pairs are stronger than A-T pairs, making GC content useful for predicting DNA stability.