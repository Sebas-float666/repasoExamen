package controllers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import models.SoftwareProject;

public class ProjectController {
    
    public Set<SoftwareProject> filterAndOrderProjects(List<SoftwareProject> projects, double minimumWorkload){
        Set<SoftwareProject> resultado=new TreeSet<>((p1,p2)->{
            int compW= Double.compare(p2.getMetrics().getWorkload(),p1.getMetrics().getWorkload());
            if(compW != 0){
                return compW;
            }
            return p1.getProjectCode().compareToIgnoreCase(p2.getProjectCode());
        });
        for(SoftwareProject project:projects){
            if(project.getMetrics().getWorkload()>=minimumWorkload){
                resultado.add(project);
            }
        }
        return resultado;
    }

    public List<SoftwareProject> classifyAndExtractProjects(List<SoftwareProject> projects, String resquestedCategory){
        Comparator<SoftwareProject> comparator=(p1,p2)->{
            int classifyPriority=Integer.compare(p1.getPriority(),p2.getPriority());
            if(classifyPriority!=0){
                return classifyPriority;
            }
            return p1.getProjectCode().compareToIgnoreCase(p2.getProjectCode());
        };
        Map<String, Set<SoftwareProject>> categories=new TreeMap<>();
        categories.put("CRITICAL",new TreeSet<>(comparator));
        categories.put("STANDARD",new TreeSet<>(comparator));
        categories.put("SMALL",new TreeSet<>(comparator));

        for(SoftwareProject project:projects){
            double Workload=project.getMetrics().getWorkload();
            int pendingTasks=project.getMetrics().getPendingTasks();

            if(Workload>=900|| pendingTasks>=18){
                categories.get("CRITICAL").add(project);
            }else if(Workload>=350){
                categories.get("STANDARD").add(project);
            }else{
                categories.get("SMALL").add(project);
            }
        }
        if(resquestedCategory==null){
            return new ArrayList<>();
        }

        String category=resquestedCategory.trim().toUpperCase();
        Set<SoftwareProject> selected = categories.get(category);

        if (selected==null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(selected);

    }
}
