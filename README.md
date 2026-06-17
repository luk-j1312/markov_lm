# Markov Language Model

## Overview
This project implements an **order-k Markov language model** for probabilistic text generation.

Given an input corpus, the model learns transition probabilities between character sequences (*k*-grams) and generates stylized pseudorandom text by repeatedly sampling likely next characters. This provides a simplified but instructive foundation for modern generative language models.

## Approach
The model treats text generation as a **Markov process**, where the next character depends only on the previous *k* characters.

Training consists of:
- Extracting all observed *k*-grams from the input text  
- Counting the frequency of each subsequent character  
- Storing these transition frequencies for efficient lookup  

The input is treated as a **circular string**, ensuring every state has a valid successor.

## Implementation Details
The model uses **symbol tables** to map each *k*-gram to its character-frequency distribution, enabling efficient frequency queries and random sampling.

Text generation begins with the initial *k*-gram and repeatedly:
1. Samples the next character according to learned probabilities  
2. Appends the sampled character to the output  
3. Updates the current state by sliding the window one character forward  

This enables training in linear time with respect to corpus size and efficient generation of long sequences.

## Concepts Used
- Markov chains  
- STs/hashing  
- Frequency distributions  
- Randomized sampling  
- Generative (weak) language modeling  

## Purpose
This assignment demonstrates how statistical sequence modeling and efficient data structures can be used to build lightweight generative systems for natural language.