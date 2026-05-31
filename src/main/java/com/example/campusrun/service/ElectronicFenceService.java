package com.example.campusrun.service;

import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class ElectronicFenceService {

    private static final List<double[]> FENCE_POLYGON = Arrays.asList(
            new double[]{39.975, 116.295},
            new double[]{39.975, 116.310},
            new double[]{39.988, 116.310},
            new double[]{39.988, 116.295}
    );

    public static class CheckpointInfo {
        public int id;
        public String name;
        public String desc;
        public double lng;
        public double lat;

        public CheckpointInfo(int id, String name, String desc, double lng, double lat) {
            this.id = id;
            this.name = name;
            this.desc = desc;
            this.lng = lng;
            this.lat = lat;
        }
    }

    public static final List<CheckpointInfo> CAMPUS_POINTS = Arrays.asList(
            new CheckpointInfo(1, "北门", "学校北门门口", 116.301, 39.982),
            new CheckpointInfo(2, "南门", "学校南门门口", 116.302, 39.978),
            new CheckpointInfo(3, "东门", "学校东门门口", 116.306, 39.980),
            new CheckpointInfo(4, "操场", "田径场主席台", 116.303, 39.980),
            new CheckpointInfo(5, "图书馆", "图书馆正门", 116.304, 39.981),
            new CheckpointInfo(6, "一食堂", "第一食堂门口", 116.300, 39.979),
            new CheckpointInfo(7, "二食堂", "第二食堂门口", 116.305, 39.978),
            new CheckpointInfo(8, "教学楼A", "教学楼A座", 116.302, 39.983),
            new CheckpointInfo(9, "教学楼B", "教学楼B座", 116.304, 39.983),
            new CheckpointInfo(10, "宿舍区", "8号宿舍楼下", 116.307, 39.977)
    );

    public boolean isInsideCampus(double lat, double lng) {
        return isPointInPolygon(lat, lng, FENCE_POLYGON);
    }

    private boolean isPointInPolygon(double lat, double lng, List<double[]> polygon) {
        boolean inside = false;
        for (int i = 0, j = polygon.size() - 1; i < polygon.size(); j = i++) {
            double xi = polygon.get(i)[0], yi = polygon.get(i)[1];
            double xj = polygon.get(j)[0], yj = polygon.get(j)[1];
            boolean intersect = ((yi > lat) != (yj > lat)) &&
                    (lng < (xj - xi) * (lat - yi) / (yj - yi) + xi);
            if (intersect) inside = !inside;
        }
        return inside;
    }

    public double calculateDistance(double lat1, double lng1, double lat2, double lng2) {
        double R = 6371000;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLng = Math.toRadians(lng2 - lng1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLng / 2) * Math.sin(dLng / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}