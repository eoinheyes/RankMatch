# COM410 CW2 Project: RankMatch - Java Card Game

## Overview

RankMatch is a 1-4 player card game. Users must predict how many cards will be dealt from a 52 card deck before a selected number of cards of a chosen rank are found.

## Rules
1. Each player selects a target rank.
2. The user selects the number of matching cards required.
3. The user predicts how many cards will be dealt before the required matches are found.
4. Cards are dealt one at a time until the required matches are found.
5. The player's score is calculated using the formula below:

## Formula

Score = |Prediction - Actual Cards Dealt| / Number of Matches Required

## Features

- A Player class containing name, score, and high score variables
- A text file that stores user's high scores
- A shuffled card deck
- Support for 1-4 players

## Planned Features

- Leaderboard
- Computer Player function


## Technologies Used
- Java
- IntelliJ IDEA
- Text file
- GitHub Copilot
