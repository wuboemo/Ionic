package com.example.upload_test.service.Impl;

import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

public class CleanCsv {

    private static List<LinkedHashMap<String, String>> result = new LinkedList<>();

//    public static void main(String[] args) {
//        List<LinkedHashMap<String, String>> dataList = readCsv.readfile("C:\\Users\\XIAOMI\\Desktop\\电缆敷设\\电缆敷设二期\\RouteModelData1.csv");
//        List<LinkedHashMap<String, String>> result = classify1(dataList);
//        for (int a = 0; a < result.size(); a++) {
//            System.out.println(result.get(a));
//        }
//    }

    public static List<LinkedHashMap<String, String>> classify(List<LinkedHashMap<String, String>> dataList) {
        int size = dataList.size();
        for (int i = 0; i < size; i++) {
            if (dataList.get(i).get("1").startsWith("\uFEFF")) { // 如果名称中包含"\uFEFF"，就将其去除 ？？？
                dataList.get(i).put("1", dataList.get(i).get("1").replace("\uFEFF", ""));
            }
            if (dataList.get(i).get("1").startsWith("/")) { // 如果名称以"/"为开头的话就将此数据添加到result中
                result.add(dataList.get(i));
            }
        }
        cableTrench(result);
//
//        String filePath = "D:\\myFile.txt";
//
//        try  {
//            FileWriter writer = new FileWriter(filePath);
//            writer.write(result.toString());
//            System.out.println("数据已成功写入D盘的文件");
//        } catch (Exception e) {
//            System.out.println("写入D盘文件时发生错误");
//            e.printStackTrace();
//        }

        return result;
    }


    public static void updateBran(List<LinkedHashMap<String, String>> dataList, int i) { // 获取到某行数据进行处理
        LinkedHashMap<String, String> line1 = dataList.get(i);
        LinkedHashMap<String, String> line2 = new LinkedHashMap<>();
        String same = line1.get("1"); // 获取到原本行数据的名称
        line2.put("1", same + "B"); // 将行数据名称的后面加上”B“，并将数据添加到line2中
        line1.replace("1", same + "A"); // 更新原本行数据的名称
        line2.put("2", line1.get("2"));
        line2.put("3", line1.get("3"));
        line2.put("4", line1.get("5"));
        line2.put("5", line1.get("8") == null ? "" : line1.get("8"));
        line2.put("6", line1.get("10") == null ? "" : line1.get("10"));
        line2.put("7", line1.get("11") == null ? "" : line1.get("11")); // 向BRANB中添加数据
        line1.put("5", line1.get("7"));
        line1.put("6", line1.get("10") == null ? "" : line1.get("10"));
        line1.put("7", line1.get("11") == null ? "" : line1.get("11"));
        int size = line1.size(); // 获取集合长度
        for (int r = 8; r <= size; r++) {
            line1.remove(String.valueOf(r)); // 移除集合中第八个元素之后的元素
        }

        for (int n = 0; n < i; n++) { // 遍历第一行数据到当前数据的前一行
            if (line1.get("5").equals(dataList.get(n).get("1")) && !dataList.get(n).get("2").equals("BRAN")) { // 如果起点数据行的起点连接.equals(某行的名称不为空且某行的类型不等于字符串BRAN)
                dataList.get(n).put("5", dataList.get(n).get("5").replaceFirst(same, line1.get("1"))); // 将此行的键为5的元素的值替换为line1的名称
            }

            if (line2.get("5").equals(dataList.get(n).get("1")) && !dataList.get(n).get("2").equals("BRAN")) { // 如果尾点数据行的尾点连接等于（某行的名称不为空且某行的类型不等于BRAN）
                dataList.get(n).put("5", dataList.get(n).get("5").replaceFirst(same, line2.get("1"))); // 将此行的键为5的元素的值替换为line2的名称
            }
        }

        int j = i + 1; // 当前行的下一行
        while (j < dataList.size() && !dataList.get(j).get("2").equals("BRAN")) { // 如果当前行的下一行存在且下一行的类型不为BRAN
            if (dataList.get(j).get("2").equals("TEXT")) { // 如果当前行的下一行的类型为TEXT(支架)
                if (!dataList.get(j).get("1").contains("S") && !line1.get("6").contains((dataList.get(j).get("10")))) { // 如果当前行的下一行的名称包含S且头部信息的电缆类型包含下一行的电缆类型
                    line1.put("6", line1.get("6") + ";" + dataList.get(j).get("10"));// 修改原本行头信息的电缆类型的值
                    line2.put("6", line2.get("6") + ";" + dataList.get(j).get("10"));// 修改原本行尾信息的电缆类型的值
                }
            }
            j++;
        }
        line1.put("6", line1.get("6").replaceFirst(";", "")); // 将原本行头部信息中电缆类型遇到的第一个；替换为”“再重新赋值
        line2.put("6", line2.get("6").replaceFirst(";", "")); // 将原本行尾部信息中电缆类型遇到的第一个；替换为”“再重新赋值

        for (int m = i; m < dataList.size(); m++) { // 遍历当前行及之后的数据
            if (line1.get("5").equals(dataList.get(m).get("1")) && !dataList.get(m).get("2").equals("BRAN")) { // 如果原本行头部信息起点连接等于 数据行的名称不为空且数据行的类型不等于BRAN
                //竖井NOZZ增加与之连接BRAN的电缆类型
                dataList.get(m).put("9", dataList.get(m).get("9") == null ? line1.get("1") : dataList.get(m).get("9").replaceFirst(same, line1.get("1")));
                if (dataList.get(m).get("1").contains("S")) {// 如果行中名称包含S
                    dataList.get(m).put("6", line1.get("6")); // 将行中的电缆类型更新为原本行的？？？
                }
            }
            if (line1.get("5").equals(dataList.get(m).get("1")) && dataList.get(m).get("2").equals("BRAN")) { // 如果原本行节点连接等于 dataList的名称不为空且dataList的类型等于BRAN
                if (dataList.get(m).get("7").equals(same)) { // 如果数据行的起点连接等于原本行起点信息的名称
                    dataList.get(m).put("7", line1.get("1")); // 更新数据行的起点连接
                    line1.put("5", dataList.get(m).get("1") + "A"); // 将原本行起点信息的节点连接更新为数据行中行的名称+A
                }
                if (dataList.get(m).get("8").equals(same)) { // 如果数据行的尾点连接信息等于原本行起点信息的名称
                    dataList.get(m).put("8", line1.get("1")); // 更新数据行的尾点连接信息
                    line1.put("5", dataList.get(m).get("1") + "B");
                }
            }

            if (line2.get("5").equals(dataList.get(m).get("1")) && !dataList.get(m).get("2").equals("BRAN")) { // 如果原本行的下一行节点连接等于 dataList的名称不为空且dataList的类型等于BRAN
                dataList.get(m).put("9", dataList.get(m).get("9") == null ? line2.get("1") : dataList.get(m).get("9").replaceFirst(same, line2.get("1")));
                if (dataList.get(m).get("1").contains("S")) {
                    dataList.get(m).put("6", line2.get("6"));
                }
            }
            if (line2.get("5").equals(dataList.get(m).get("1")) && dataList.get(m).get("2").equals("BRAN")) {
                if (dataList.get(m).get("7").equals(same)) {
                    dataList.get(m).put("7", line2.get("1"));
                    line2.put("5", dataList.get(m).get("1") + "A");
                }
                if (dataList.get(m).get("8").equals(same)) {
                    dataList.get(m).put("8", line2.get("1"));
                    line2.put("5", dataList.get(m).get("1") + "B");
                }
            }
        }

        //去除连接关系中的Unset值，确保所有连接元件可在邻接表元件列表中找到
        if (line2.get("1").contains("C")) { // 如果原本行的下一行的名称包含C
            /**
             *  j与i+1相等就将原本行的名称拼接原本行的下一行的节点连接赋给原本行的下一行的节点连接
             *  否则将dataList.get(j - 1)的名称拼接原本行的下一行的节点连接赋给原本行的下一行的节点连接
             */
            line2.put("5", (j == i + 1) ? line1.get("1") + ";" + line2.get("5") : (dataList.get(j - 1).get("1") + ";" + line2.get("5")));
            if (line2.get("5").endsWith(";")) { // 如果原本行的下一行的节点连接以；结尾
                line2.put("5", line2.get("5").substring(0, line2.get("5").length() - 1));// 将原本行的下一行的节点连接去掉；并将其赋给原本行的下一行的节点连接
            }
        }
        /**
         *  j与i+1相等就将原本行的节点连接拼接原本行的下一行的名称赋给原本行的下一行的节点连接
         *  否则将原本行的节点连接赋给原本行的节点连接
         */
        line1.put("5", (j == i + 1) ? line1.get("5") + ";" + line2.get("1") : line1.get("5"));
        dataList.set(i, line1); // 设置原本行的信息
        dataList.add(i + 1, line2); // 将原本行的下一行的信息添加到dataList中
    }

    public static void updateComponent(LinkedHashMap<String, String> component, String attaWidth, String type, String ratio) {
        if (component.get("2").equals("ATTA")) { // 如果类型等于ATTA
            component.put("3", attaWidth); // 修改宽度的值
        }
        component.put("4", component.get("6"));
        component.put("5", component.get("9"));
        component.put("6", type);
        component.put("7", ratio); // 以上均为设置值或更新值
        int size = component.size();
        for (int r = 8; r <= 11; r++) { // 移除列表中8之后的元素
            component.remove(String.valueOf(r));
        }
    }

    public static int returnSize(String str, String size) {
        if (size.equals("width")) {
            if (str.split("X").length < 3) {
                return Integer.parseInt(str.split("X")[0]);
            } else {
                return Math.min(Integer.parseInt(str.split("X")[0]), Integer.parseInt(str.split("X")[2]));
            }
        } else if (size.equals("height")) {
            if (str.split("X").length < 3) {
                return Integer.parseInt(str.split("X")[1]);
            } else {
                return Math.min(Integer.parseInt(str.split("X")[1]), Integer.parseInt(str.split("X")[3]));
            }
        } else {
            return 0;
        }
    }

    public static void cableTrench(List<LinkedHashMap<String, String>> dataList) {
        String head = "";
        String tail = "";
        String tailWidth = "";
        String type = "";
        String ratio = "";
        String headPosition = "";
        String tailPosition = "";
        double length = 0;
        String headATTA = ""; // ？
        String tailATTA = ""; // ？
        StringBuilder text = new StringBuilder();
        String equiSize = "";
        boolean hasheadATTA = false; // ？
        boolean hastailATTA = false; // ？
        int size = dataList.size();
        int headNum = 0;
        int tailNum = 0;
        String mtext = "";
        String ltext = "";
        String mnozz = "";
        String lnozz = "";
        for (int i = 0; i < size; i++) {
//            System.out.println(dataList.get(i).get("1"));
            //如果这一行类型是BRAN
            if (dataList.get(i).get("2").equals("BRAN")) { // 获取到类型
                updateBran(dataList, i);
                head = dataList.get(i).get("1"); // 获取行内的名称
                headPosition = dataList.get(i).get("4"); // 获取坐标
                headNum = i;
                i++;
                size++;
                tail = dataList.get(i).get("1"); // 获取尾名称
                tailWidth = dataList.get(i).get("3");// 获取尾 高*宽
                type = dataList.get(i).get("6"); // 获取电缆类型
                ratio = dataList.get(i).get("7"); // 获取电缆容积率
                tailPosition = dataList.get(i).get("4"); // 获取电缆尾坐标
                text = new StringBuilder();
                length = 0;
                tailNum = i;
                hasheadATTA = false;
                hastailATTA = false;
                if (i + 1 != size && !dataList.get(i + 1).get("2").equals("BRAN") && dataList.get(i).get("1").contains("C")) { // 如果i+1不等于dataList的长度且下一行的类型等于BRAN且本行的名称包含C
                    //下一行头连接为BRAN头名称
                    dataList.get(i + 1).put("9", dataList.get(i + 1).get("9") == null ? head : dataList.get(i + 1).get("9") + ";" + head); // 9是头连接信息吗？ 如果下一行头连接信息为空，将名称赋给头连接信息，否则将头链接信息加名称赋给头连接信息
//                    updateComponent(dataList.get(i+1));
                    //下一行尾连接为BRAN-A的尾连接
                    dataList.get(i - 1).replace("5", dataList.get(i - 1).get("5").isEmpty() ? dataList.get(i + 1).get("1") : dataList.get(i - 1).get("5") + ";" + dataList.get(i + 1).get("1"));
                }
                if (i + 1 != size && !dataList.get(i + 1).get("2").equals("BRAN") && (dataList.get(i).get("1").contains("T") || dataList.get(i).get("1").contains("P"))) {
                    for (int j = i + 1; j < dataList.size() && !dataList.get(j).get("2").equals("BRAN") && !dataList.get(j).get("2").equals("EQUI"); j++) { // 如果j<集合长度且名称不等于BRAN且不等于EQUI
                        if (dataList.get(j).get("2").equals("TEXT")) { // 如果名称等于TEXT就将名称拼接在text后方
                            text.append(dataList.get(j).get("1")).append(";");
                        }
                    }
                }
            } else { // 如果类型不是BRAN
                if (dataList.get(i).get("1").contains("C")) { // 如果名称包含C
                    if (dataList.get(i - 1).get("2").equals("BRAN")) { // 如果集合中的上一个元素的类型等于BRAN
                        dataList.get(i).put("9", dataList.get(i).get("9") == null ? dataList.get(i - 2).get("1") : dataList.get(i).get("9")); // 如果i的尾连接信息为空，则获取上上一个元素的名称赋值，否则保持原本的值
                    } else {
                        // 如果i的尾连接信息为空，则获取上一个元素的名称赋值，否则获取原本的值拼接并拼接上一个元素的名称
                        dataList.get(i).put("9", dataList.get(i).get("9") == null ? dataList.get(i - 1).get("1") : dataList.get(i).get("9") + ";" + dataList.get(i - 1).get("1"));
                    }
                    //增加尾连接信息
                    if (i + 1 != size && !dataList.get(i + 1).get("2").equals("BRAN")) { // 如果下一个元素的类型不等于BRAN
                        dataList.get(i).put("9", dataList.get(i).get("9") == null ? dataList.get(i + 1).get("1") : dataList.get(i).get("9") + ";" + dataList.get(i + 1).get("1"));
                    } else {
                        dataList.get(i).put("9", dataList.get(i).get("9") == null ? tail : dataList.get(i).get("9") + ";" + tail);
                    }
                    updateComponent(dataList.get(i), tailWidth, type, ratio);
                }
                if (dataList.get(i).get("1").contains("T")) { // 如果名称中包含T
                    if (dataList.get(i).get("2").equals("ATTA")) { // 如果类型等于ATTA
                        if (dataList.get(i).get("6").equals(headPosition)) { // 如果电缆类型等于坐标 ？？？？？？
                            dataList.get(i).put("4", headPosition);
                            dataList.get(i).put("5", (head + ";" + text).replaceFirst(".$", ""));    //ATTA“5
                            dataList.get(i).put("6", dataList.get(headNum).get("6")); // 重置dataList中的值
                            hasheadATTA = true;
                            headATTA = dataList.get(i).get("1");
                            dataList.get(headNum).put("5", (headATTA + ";" + dataList.get(headNum).get("5")).replaceFirst(".$", ""));    //BRAN与ATTA连接
                        } else {
                            dataList.get(i).put("4", tailPosition);
                            dataList.get(i).put("5", (tail + ";" + text).replaceFirst(".$", ""));    //ATTA“5
                            dataList.get(i).put("6", dataList.get(tailNum).get("6"));
                            hastailATTA = true;
                            tailATTA = dataList.get(i).get("1");
                            dataList.get(tailNum).put("5", (tailATTA + ";" + dataList.get(tailNum).get("5")).replaceFirst(".$", ""));    //BRAN与ATTA连接
                        }
                        dataList.get(i).put("7", "100");
                        dataList.get(i).put("3", tailWidth); // 设置dataList中相关信息
                    } else if (dataList.get(i).get("2").equals("TEXT")) { // 如果类型等于TEXT
                        dataList.get(i).put("3", dataList.get(i).get("15") + "X" + dataList.get(i).get("14"));
                        dataList.get(i).put("4", String.valueOf(length));
                        dataList.get(i).put("6", dataList.get(i).get("10"));
                        dataList.get(i).put("7", dataList.get(i).get("11"));
                        dataList.get(i).put("8", dataList.get(i).get("12"));
                        if (dataList.get(headNum).get("7").isEmpty()) {
                            dataList.get(headNum).put("7", dataList.get(i).get("7"));
                            dataList.get(tailNum).put("7", dataList.get(i).get("7"));
                        }
                        for (int r = 9; r <= 15; r++) { // 去除第10到16的元素
                            dataList.get(i).remove(String.valueOf(r));
                        }
                        if (hasheadATTA) { // 是否有头部ATTA
                            dataList.get(i).put("5", headATTA + ";");
                        } else {
                            dataList.get(i).put("5", head + ";");
                            dataList.get(headNum).put("5", text.toString().replaceFirst(".$", ""));   //BRAN“
                        }
                        if (hastailATTA) { // 是否有尾部ATTA
                            dataList.get(i).put("5", dataList.get(i).get("5") + tailATTA);
                        } else {
                            dataList.get(i).put("5", dataList.get(i).get("5") + tail);
                            dataList.get(tailNum).put("5", text.toString().replaceFirst(".$", ""));  //BRAN“5
                        }
                    } else { // 如果类型不等于TEXT
                        String[] cHeadPosition = new String[3];
                        if (dataList.get(i - 1).get("2").equals("ATTA") || dataList.get(i - 1).get("2").equals("BRAN")) { // 如果下一个元素的名称等于ATTA或者等于BRAN
                            cHeadPosition = dataList.get(i - 1).get("4").split(";"); // ？？？？？这里的 4 和下面的 6 是指？？？
                        } else {
                            cHeadPosition = dataList.get(i - 1).get("6").split(";");
                        }
                        String[] cTailPosition = dataList.get(i).get("6").split(";"); // 获取尾连接数组
                        length += Math.sqrt(Double.parseDouble(cHeadPosition[0]) * Double.parseDouble(cTailPosition[0]) + Double.parseDouble(cHeadPosition[1]) * Double.parseDouble(cTailPosition[1]) + Double.parseDouble(cHeadPosition[2]) * Double.parseDouble(cTailPosition[2]));
                        if (dataList.get(i + 1).get("2").equals("ATTA") || dataList.get(i + 1).get("2").equals("TEXT")) {
                            cHeadPosition = dataList.get(i).get("6").split(";");
                            cTailPosition = tailPosition.split(";");
                            ;
                            length += Math.sqrt(Double.parseDouble(cHeadPosition[0]) * Double.parseDouble(cTailPosition[0]) + Double.parseDouble(cHeadPosition[1]) * Double.parseDouble(cTailPosition[1]) + Double.parseDouble(cHeadPosition[2]) * Double.parseDouble(cTailPosition[2]));
                        }
                    }
                }
                if (dataList.get(i).get("1").contains("P")) { // 如果名称中包含P
                    if (dataList.get(i).get("2").equals("ATTA")) {
                        if (dataList.get(i).get("6").equals(headPosition)) {
                            dataList.get(i).put("4", headPosition);
                            dataList.get(i).put("5", head);
                            dataList.get(i).put("6", dataList.get(headNum).get("6"));
                            hasheadATTA = true;
                            headATTA = dataList.get(i).get("1");
                            dataList.get(i).put("5", (head + ";" + text).replaceFirst(".$", ""));    //ATTA“5
                            dataList.get(headNum).put("5", (headATTA + ";" + dataList.get(headNum).get("5")).replaceFirst(".$", ""));    //BRAN与ATTA连接
                        } else {
                            dataList.get(i).put("4", tailPosition);
                            dataList.get(i).put("5", tail);
                            dataList.get(i).put("6", dataList.get(tailNum).get("6"));
                            hastailATTA = true;
                            tailATTA = dataList.get(i).get("1");
                            dataList.get(i).put("5", (tail + ";" + text).replaceFirst(".$", ""));    //ATTA“5
                            dataList.get(tailNum).put("5", (tailATTA + ";" + dataList.get(tailNum).get("5")).replaceFirst(".$", ""));    //BRAN与ATTA连接
                        }
                        dataList.get(i).put("7", "100");
                        dataList.get(i).put("3", tailWidth);
                    } else {
                        dataList.get(i).put("3", dataList.get(i).get("14") + "X" + dataList.get(i).get("14")); // 14 ？？？？？
                        dataList.get(i).put("4", String.valueOf(length));
                        dataList.get(i).put("6", dataList.get(i).get("10"));
                        dataList.get(i).put("7", dataList.get(i).get("11"));
                        if (dataList.get(headNum).get("7").isEmpty()) {
                            dataList.get(headNum).put("7", dataList.get(i).get("7"));
                            dataList.get(tailNum).put("7", dataList.get(i).get("7"));
                        }
                        for (int r = 8; r <= 14; r++) { // 移除第9到15个元素
                            dataList.get(i).remove(String.valueOf(r));
                        }
                        if (hasheadATTA) {
                            dataList.get(i).put("5", headATTA + ";");
                        } else {
                            dataList.get(i).put("5", head + ";");
                            dataList.get(headNum).put("5", text.toString().replaceFirst(".$", ""));   //BRAN“
                        }
                        if (hastailATTA) {
                            dataList.get(i).put("5", dataList.get(i).get("5") + tailATTA);
                        } else {
                            dataList.get(i).put("5", dataList.get(i).get("5") + tail);
                            dataList.get(tailNum).put("5", text.toString().replaceFirst(".$", ""));   //BRAN“
                        }
                    }
                }
                if (dataList.get(i).get("1").contains("S")) { // 如果名称中包含S
                    if (dataList.get(i).get("2").equals("EQUI")) {
                        mnozz = ""; // 这些变量指的是什么意思？？？
                        lnozz = "";
                        int j = i + 1;
                        int numOfText = 0;
                        while (j < dataList.size() && !dataList.get(j).get("2").equals("EQUI")) {
                            if (dataList.get(j).get("2").equals("TEXT")) {
                                if(!dataList.get(j).containsKey("5")){
                                    j++;
                                    continue;
                                }
                                if (dataList.get(j).get("6").equals("M")) {
                                    mtext = dataList.get(j).get("1");
                                } else {
                                    ltext = dataList.get(j).get("1");
                                }
                                numOfText++;
                            } else {
                                if (dataList.get(j).get("6").contains("M")) {
                                    mnozz += dataList.get(j).get("1") + ";"; // 拼接操作
                                }
                                if (dataList.get(j).get("6").contains("L")) {
                                    lnozz += dataList.get(j).get("1") + ";";
                                }
                            }
                            j++;
                        }
                        dataList.get(i).put("3", dataList.get(i).get("3").split("X")[0] + "X" + Integer.parseInt(dataList.get(i).get("3").split("X")[1]) / numOfText);
                        equiSize = dataList.get(i).get("3");
                    } else if (dataList.get(i).get("2").equals("NOZZ")) {
                        if (!dataList.get(i).containsKey("5")) {
                            continue;
                        }
                        dataList.get(i).put("3", equiSize);

                        dataList.get(i).put("7", "100");

                        if (dataList.get(i).get("6").contains("M")) {
                            dataList.get(i).put("5", dataList.get(i).get("9") + ";" + mnozz.replace(dataList.get(i).get("1") + ";", "").replaceFirst(".$", ""));
                            dataList.get(i).put("8", dataList.get(i).get("6").contains("L") ? mtext + ";" + ltext : mtext);
                        } else if (dataList.get(i).get("6").contains("L")) {
                            dataList.get(i).put("5", dataList.get(i).get("9") + ";" + lnozz.replace(dataList.get(i).get("1") + ";", "").replaceFirst(".$", ""));
                            dataList.get(i).put("8", ltext);
                        }
                        dataList.get(i).remove("9");
                    } else {
                        dataList.get(i).put("3", equiSize);
                    }
                }
            }
        }
    }
}
