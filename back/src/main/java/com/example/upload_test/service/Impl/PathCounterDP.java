package com.example.upload_test.service.Impl;

import java.util.Scanner;

/**
 * 动态规划
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PathCounterDP {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 输入矩阵大小
        System.out.print("请输入矩阵的行数 (x)：");
        int rows = 6;
        System.out.print("请输入矩阵的列数 (y)：");
        int cols = 6;

        // 输入起点和终点
        System.out.print("请输入起点坐标 (x y)：");
        int startX = 0;
        int startY = 0;

        System.out.print("请输入终点坐标 (x y)：");
        int endX = 0;
        int endY = 1;

        List<List<int[]>> allPaths = countPathsDPWithPaths(rows, cols, startX, startY, endX, endY);
        System.out.println("Total paths: " + allPaths.size());
        for (List<int[]> path : allPaths) {
            for (int[] point : path) {
                System.out.print("(" + point[0] + "," + point[1] + ") ");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static List<List<int[]>> countPathsDPWithPaths(int rows, int cols, int startX, int startY, int endX, int endY) {
        List<List<int[]>>[][] dp = new ArrayList[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                dp[i][j] = new ArrayList<>();
            }
        }

        List<int[]> initialPath = new ArrayList<>();
        initialPath.add(new int[]{startX, startY});
        dp[startX][startY].add(initialPath);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == startX && j == startY) continue;

                if (i > 0) { // 从上方
                    for (List<int[]> path : dp[i - 1][j]) {
                        List<int[]> newPath = new ArrayList<>(path);
                        newPath.add(new int[]{i, j});
                        dp[i][j].add(newPath);
                    }
                }

                if (j > 0) { // 从左侧
                    for (List<int[]> path : dp[i][j - 1]) {
                        List<int[]> newPath = new ArrayList<>(path);
                        newPath.add(new int[]{i, j});
                        dp[i][j].add(newPath);
                    }
                }
            }
        }

        return dp[endX][endY];
    }
}

