# 🔁 Palindrome Linked List in Java

This project implements a program in Java to check whether a singly linked list is a palindrome or not.

A linked list is considered a palindrome if the sequence of elements is the same when read forward and backward.

## 📌 Problem Statement

Given the head of a singly linked list, determine whether the list represents a palindrome.

Example:
Input:  1 → 2 → 3 → 2 → 1
Output: True

Input:  1 → 2 → 3 → 4
Output: False

## 🧠 Approach Used

The palindrome check is performed using an optimized approach:

Find the middle of the linked list using Slow and Fast pointers.

Reverse the second half of the list.

Compare the first half and reversed second half.

Return true if all elements match, otherwise false.

⏱ Time Complexity

O(n) — Traversing the list

## 💾 Space Complexity

O(1) — No extra data structure used (in-place reversal)

🛠 Features

Custom Node class

Efficient two-pointer technique

In-place linked list reversal

Clean and modular implementation

Beginner-friendly DSA practice project

## 📂 Project Structure
PalindromeLinkedList.java


Contains:

Node class

Insert function

Reverse function

Palindrome check function

Main method for testing

## 🎯 Learning Outcomes

Mastered Linked List traversal

Understood Fast & Slow pointer technique

Learned in-place list reversal

Improved problem-solving skills in Data Structures

## 🚀 How to Run

Clone the repository

Compile the file:

javac PalindromeLinkedList.java


Run:

java PalindromeLinkedList

## 📚 Concepts Practiced

Linked List

Two Pointer Technique

Reversal Algorithm

Time & Space Complexity Analysis# Pallindrome_in_linked_list
