package com.example.upload_test.entity;

public class Component {
    private String name; // 元件名称
    private String type; // 元件类型
    private String size; // 宽X高
    private String startPoint; // 起点坐标
    private String tailPoint; // 尾点坐标
    private String nodePoint; // 节点坐标
    private Component startConnection; // 起点连接
    private Component tailConnection; // 尾点连接
    private Component nodeConnection; // 节点连接
    private String cableType; // 电缆类型
    private String ratio; // 容积率
    private String pipeDiameter; // 管径（Cable buried pipe）
    private String distributorPoint; // 配电点（Cable buried pipe）
    private Component MountBridgeNode; // 上桥架节点（Cable buried pipe）
    private String singleOrString; // 单双侧(Cable trench)
    private String layerNumber; // 支架层数(Cable trench)
    private String separationDistance; // 间距B(Cable trench)
    private String SupportWidth; // 支架宽度(Cable trench)
    private String pipeRows; // 排管层数(Cable pipe)
    private String pipeTubes; // 各层管子数(Cable pipe)
    private String calandriaOD; // 排管OD (Cable pipe)

    public Component() {
    }

    public Component(String name, String type, String size, String startPoint, String tailPoint, String nodePoint, Component startConnection, Component tailConnection, Component nodeConnection, String cableType, String ratio, String pipeDiameter, String distributorPoint, Component mountBridgeNode, String singleOrString, String layerNumber, String separationDistance, String supportWidth, String pipeRows, String pipeTubes, String calandriaOD) {
        this.name = name;
        this.type = type;
        this.size = size;
        this.startPoint = startPoint;
        this.tailPoint = tailPoint;
        this.nodePoint = nodePoint;
        this.startConnection = startConnection;
        this.tailConnection = tailConnection;
        this.nodeConnection = nodeConnection;
        this.cableType = cableType;
        this.ratio = ratio;
        this.pipeDiameter = pipeDiameter;
        this.distributorPoint = distributorPoint;
        MountBridgeNode = mountBridgeNode;
        this.singleOrString = singleOrString;
        this.layerNumber = layerNumber;
        this.separationDistance = separationDistance;
        SupportWidth = supportWidth;
        this.pipeRows = pipeRows;
        this.pipeTubes = pipeTubes;
        this.calandriaOD = calandriaOD;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getStartPoint() {
        return startPoint;
    }

    public void setStartPoint(String startPoint) {
        this.startPoint = startPoint;
    }

    public String getTailPoint() {
        return tailPoint;
    }

    public void setTailPoint(String tailPoint) {
        this.tailPoint = tailPoint;
    }

    public String getNodePoint() {
        return nodePoint;
    }

    public void setNodePoint(String nodePoint) {
        this.nodePoint = nodePoint;
    }

    public Component getStartConnection() {
        return startConnection;
    }

    public void setStartConnection(Component startConnection) {
        this.startConnection = startConnection;
    }

    public Component getTailConnection() {
        return tailConnection;
    }

    public void setTailConnection(Component tailConnection) {
        this.tailConnection = tailConnection;
    }

    public Component getNodeConnection() {
        return nodeConnection;
    }

    public void setNodeConnection(Component nodeConnection) {
        this.nodeConnection = nodeConnection;
    }

    public String getCableType() {
        return cableType;
    }

    public void setCableType(String cableType) {
        this.cableType = cableType;
    }

    public String getRatio() {
        return ratio;
    }

    public void setRatio(String ratio) {
        this.ratio = ratio;
    }

    public String getPipeDiameter() {
        return pipeDiameter;
    }

    public void setPipeDiameter(String pipeDiameter) {
        this.pipeDiameter = pipeDiameter;
    }

    public String getDistributorPoint() {
        return distributorPoint;
    }

    public void setDistributorPoint(String distributorPoint) {
        this.distributorPoint = distributorPoint;
    }

    public Component getMountBridgeNode() {
        return MountBridgeNode;
    }

    public void setMountBridgeNode(Component mountBridgeNode) {
        MountBridgeNode = mountBridgeNode;
    }

    public String getSingleOrString() {
        return singleOrString;
    }

    public void setSingleOrString(String singleOrString) {
        this.singleOrString = singleOrString;
    }

    public String getLayerNumber() {
        return layerNumber;
    }

    public void setLayerNumber(String layerNumber) {
        this.layerNumber = layerNumber;
    }

    public String getSeparationDistance() {
        return separationDistance;
    }

    public void setSeparationDistance(String separationDistance) {
        this.separationDistance = separationDistance;
    }

    public String getSupportWidth() {
        return SupportWidth;
    }

    public void setSupportWidth(String supportWidth) {
        SupportWidth = supportWidth;
    }

    public String getPipeRows() {
        return pipeRows;
    }

    public void setPipeRows(String pipeRows) {
        this.pipeRows = pipeRows;
    }

    public String getPipeTubes() {
        return pipeTubes;
    }

    public void setPipeTubes(String pipeTubes) {
        this.pipeTubes = pipeTubes;
    }

    public String getCalandriaOD() {
        return calandriaOD;
    }

    public void setCalandriaOD(String calandriaOD) {
        this.calandriaOD = calandriaOD;
    }

    @Override
    public String toString() {
        return "Component{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", size='" + size + '\'' +
                ", startPoint='" + startPoint + '\'' +
                ", tailPoint='" + tailPoint + '\'' +
                ", nodePoint='" + nodePoint + '\'' +
                ", startConnection=" + startConnection +
                ", tailConnection=" + tailConnection +
                ", nodeConnection=" + nodeConnection +
                ", cableType='" + cableType + '\'' +
                ", ratio=" + ratio +
                ", pipeDiameter=" + pipeDiameter +
                ", distributorPoint='" + distributorPoint + '\'' +
                ", MountBridgeNode=" + MountBridgeNode +
                ", singleOrString='" + singleOrString + '\'' +
                ", layerNumber=" + layerNumber +
                ", separationDistance=" + separationDistance +
                ", SupportWidth=" + SupportWidth +
                ", pipeRows=" + pipeRows +
                ", pipeTubes=" + pipeTubes +
                ", calandriaOD='" + calandriaOD + '\'' +
                '}';
    }
}
