package com.example.upload_test.service.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * 枚举
 */

public class PathCounter {
    private static int[] dx = {-1, 1, 0, 0};
    private static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 输入矩阵大小
        System.out.print("请输入矩阵的行数 (x)：");
        int rows = 67;
        System.out.print("请输入矩阵的列数 (y)：");
        int cols = 67;

        // 输入起点和终点
        System.out.print("请输入起点坐标 (x y)：");
        int startX = 0;
        int startY = 0;

        System.out.print("请输入终点坐标 (x y)：");
        int endX = 1;
        int endY = 0;

        boolean[][] visited = new boolean[rows][cols];
        List<List<int[]>> allPaths = new ArrayList<>();
        List<int[]> currentPath = new ArrayList<>();

        countPaths(startX, startY, endX, endY, visited, rows, cols, currentPath, allPaths);

//        System.out.println("Total paths: " + allPaths.size());
//        for (List<int[]> path : allPaths) {
//            for (int[] point : path) {
//                System.out.print("(" + point[0] + "," + point[1] + ") ");
//            }
//            System.out.println();
//        }

        System.out.println("Total paths: " + allPaths.size());

        scanner.close();
    }

    private static boolean isValidMove(int x, int y, boolean[][] visited, int rows, int cols) {
        return x >= 0 && x < rows && y >= 0 && y < cols && !visited[x][y];
    }

    private static void countPaths(int x, int y, int endX, int endY, boolean[][] visited, int rows, int cols,
                                   List<int[]> currentPath, List<List<int[]>> allPaths) {
        if (x == endX && y == endY) {
            currentPath.add(new int[]{x, y});
            allPaths.add(new ArrayList<>(currentPath));
            currentPath.remove(currentPath.size() - 1);
            return;
        }
        visited[x][y] = true;
        currentPath.add(new int[]{x, y});
        for (int i = 0; i < 4; i++) {
            int newX = x + dx[i];
            int newY = y + dy[i];
            if (isValidMove(newX, newY, visited, rows, cols)) {
                countPaths(newX, newY, endX, endY, visited, rows, cols, currentPath, allPaths);
            }
        }
        currentPath.remove(currentPath.size() - 1);
        visited[x][y] = false;
    }
}