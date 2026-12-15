package org.insightcentre.tbischeduling.reports;

import framework.reports.visualization.plot.lineplot.LinePlot;
import framework.reports.visualization.plot.lineplot.LinePlotFunctions;
import framework.reports.visualization.plot.scatterplot.ScatterPlot;
import framework.reports.visualization.plot.scatterplot.ScatterPlotFunctions;
import org.insightcentre.tbischeduling.datamodel.Scenario;
import org.insightcentre.tbischeduling.datamodel.Summary;

public class ExportReport extends AbstractReport{
    public ExportReport(Scenario base, String reportDir){
        super(base,reportDir);
    }

    public void content(){
        section("Introduction");

        paragraph("This report compares the summary results for the 480 instances of the cumulative flow-shop benchmarks by different criteria. We compare the local search and CP results");

        clearpage();
        section("Direct CP/Local Comparison for FS, PNW, NW");

        LinePlot<Summary> localLpBound = new LinePlot<>();
        markers(localLpBound);
        localLpBound.addPlot("CP Bound FS","draw=red",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpBoundFS));
        localLpBound.addPlot("JLB","draw=blue",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getJLB));
        localLpBound.addPlot("CLB","draw=green",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCLB));
        localLpBound.addPlot("DLB","draw=grey",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getDLB));
        localLpBound.//title("CP Bounds").
                xlabel("Instance").
                ylabel("Cost").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"bounds",tex);

        LinePlot<Summary> localLpFS = new LinePlot<>();
        markers(localLpFS);
        localLpFS.addPlot("CP FS","draw=blue",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpFS));
        localLpFS.addPlot("Local FS","draw=green",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getLocalFS));
        localLpFS.addPlot("CP Bound FS","draw=red",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpBoundFS));
        localLpFS.//title("Local/CP FS").
                xlabel("Instance").
                ylabel("Cost").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"localLpFS",tex);

        LinePlot<Summary> localLpPWN = new LinePlot<>();
        markers(localLpPWN);
        localLpPWN.addPlot("CP PNW","draw=blue",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpPNW));
        localLpPWN.addPlot("Local PNW","draw=green",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getLocalPNW));
        localLpPWN.addPlot("CP Bound PNW","draw=red",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpBoundPNW));
        localLpPWN.//title("Local/CP PWN").
                xlabel("Instance").
                ylabel("Cost").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"localLpPNW",tex);

        LinePlot<Summary> localLpNW = new LinePlot<>();
        markers(localLpNW);
        localLpNW.addPlot("CP NW","draw=blue",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpNW));
        localLpNW.addPlot("Local NW","draw=green",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getLocalNW));
        localLpNW.addPlot("CP Bound NW","draw=red",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpBoundNW));
        localLpNW.//title("Local/CP NW").
                xlabel("Instance").
                ylabel("Cost").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"localLpNW",tex);

        LinePlot<Summary> localLpVariants = new LinePlot<>();
        markers(localLpVariants);
        localLpVariants.addPlot("CP FS","draw=blue",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpFS));
        localLpVariants.addPlot("CP PNW","draw=green",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpPNW));
        localLpVariants.addPlot("CP NW","draw=red",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpNW));
        localLpVariants.//title("Local/CP NW").
                xlabel("Instance").
                ylabel("Cost").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"localLpVariants",tex);


        section("Local/CP Diagonal Comparison by 2D Scatter Plot for FS, PNW, NW");

        new ScatterPlot<>(base.getListSummary(), Summary::getLocalFS,Summary::getCpFS,Summary::getGapFS).
//                addLine(0,0,4500,4500).
                title("Local/CP Comparison FS Cost (Colored by Gap Percent)").
                xlabel("Local").
                ylabel("CP").
                width(22).
                height(12).
                generate().
                latex(tex);

        new ScatterPlot<>(base.getListSummary(), Summary::getLocalPNW,Summary::getCpPNW,Summary::getGapPNW).
                title("Local/CP Comparison PNW Cost (Colored by Gap Percent)").
                xlabel("Local").
                ylabel("CP").
                width(22).
                height(12).
                generate().
                latex(tex);

        new ScatterPlot<>(base.getListSummary(), Summary::getLocalNW,Summary::getCpNW,Summary::getGapNW).
                title("Local/CP Comparison NW Cost (Colored by Gap Percent)").
                xlabel("Local").
                ylabel("CP").
                width(22).
                height(12).
                generate().
                latex(tex);

        section("Comparison Local/CP by Difference Local-CP for FS, PNW, NW");

        ScatterPlot<Summary> sp1 = new ScatterPlot<>();
        groupMarkers(sp1);
        sp1.addPlot("",base.getListSummary(),
                new ScatterPlotFunctions<>(this::group,this::diffFSPercent,Summary::getGapFS));

        sp1.//title("FS Grouped Diff Percent (Local-CP)/CP (Colored by CP Gap Percent)").
                xlabel("Group").
                ylabel("Diff Percent").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp1",tex);

        ScatterPlot<Summary> sp2 = new ScatterPlot<>();
        groupMarkers(sp2);
        sp2.addPlot("",base.getListSummary(),
                new ScatterPlotFunctions<>(this::group,this::diffPNWPercent,Summary::getGapPNW));
        sp2.//title("PWN Grouped Diff Percent (Local-CP)/CP (Colored by CP Gap Percent)").
                xlabel("Group").
                ylabel("Diff Percent").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp2",tex);

        ScatterPlot<Summary> sp3 = new ScatterPlot<>();
        groupMarkers(sp3);
        sp3.addPlot("",base.getListSummary(),
                new ScatterPlotFunctions<>(this::group,this::diffNWPercent,Summary::getGapNW));
        sp3.//title("NW Grouped Diff Percent (Local-CP)/CP (Colored by CP Gap Percent)").
                xlabel("Group").
                ylabel("Diff Percent").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp3",tex);


        section("Cost CP for Problem Variants");

        LinePlot<Summary> lp = new LinePlot<>();
        markers(lp);
        lp.addPlot("CP FS",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpFS));
        lp.addPlot("CP PNW",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpPNW));
        lp.addPlot("CP NW",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getCpNW));
        lp.title("Cost CP").
                xlabel("Instance").
                ylabel("Cost").
                width(22).
                height(12).
                generate().
                latex(tex);

        section("Gap CP for Problem Variants");

        LinePlot<Summary> gapLp = new LinePlot<>();
        markers(gapLp);
        gapLp.addPlot("CP FS",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getGapFS));
        gapLp.addPlot("CP PNW",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getGapPNW));
        gapLp.addPlot("CP NW",base.getListSummary(),new LinePlotFunctions<>(Summary::getNr, Summary::getGapNW));
        gapLp.title("Gap CP").
                xlabel("Instance").
                ylabel("Optimality Gap Percent").
                width(22).
                height(12).
                generate().
                latex(tex);

        section("Grouped Results for FS, PNW, NW");

        new ScatterPlot<>(base.getListSummary(), this::group,Summary::getCpFS,Summary::getGapFS).
                title("FS Grouped Cost (Colored by Gap Percent)").
                xlabel("Group").
                ylabel("Cost").
                width(22).
                height(12).
                generate().
                latex(tex);

        new ScatterPlot<>(base.getListSummary(), this::group,Summary::getCpPNW,Summary::getGapPNW).
                title("PNW Grouped Cost (Colored by Gap Percent)").
                xlabel("Group").
                ylabel("Cost").
                width(22).
                height(12).
                generate().
                latex(tex);

        new ScatterPlot<>(base.getListSummary(), this::group,Summary::getCpNW,Summary::getGapNW).
                title("NW Grouped Cost (Colored by Gap Percent)").
                xlabel("Group").
                ylabel("Cost").
                width(22).
                height(12).
                generate().
                latex(tex);

        section("Diff CPO-CPSat");

        ScatterPlot<Summary> sp4 = new ScatterPlot<>();
        diffMarkers(sp4);
        sp4.addPlot("",base.getListSummary(), new ScatterPlotFunctions<>(this::group,this::diffFSCPO,Summary::getGapFS)).
//             title("FS Grouped Diff CPSat-CPO (Colored by CP Gap Percent)").
        xlabel("Group").
                ylabel("Diff").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp4",tex);

        ScatterPlot<Summary> sp5 = new ScatterPlot<>();
        diffMarkers(sp5);
        sp5.addPlot("",base.getListSummary(), new ScatterPlotFunctions<>(this::group,this::diffPNWCPO,Summary::getGapPNW)).
                addLevel("","lightgray",0).
//                title("PWN Grouped Diff CPSat-CPO (Colored by CP Gap Percent)").
        xlabel("Group").
                ylabel("Diff").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp5",tex);

        ScatterPlot<Summary> sp6 = new ScatterPlot<>();
        diffMarkers(sp6);
        sp6.addPlot("",base.getListSummary(), new ScatterPlotFunctions<>(this::group,this::diffNWCPO,Summary::getGapNW)).
                addLevel("","lightgray",0).
//                title("NW Grouped Diff CPSat-CPO (Colored by CP Gap Percent)").
        xlabel("Group").
                ylabel("Diff").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp6",tex);

        ScatterPlot<Summary> sp7 = new ScatterPlot<>();
        diffPercentMarkers(sp7);
        sp7.addPlot("",base.getListSummary(), new ScatterPlotFunctions<>(this::group,this::diffFSCPOPercent,Summary::getGapFS)).
//             title("FS Grouped Diff Percent (CPSat-CPO)/CPO (Colored by CP Gap Percent)").
        xlabel("Group").
                ylabel("Diff Percent").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp7",tex);

        ScatterPlot<Summary> sp8 = new ScatterPlot<>();
        diffPercentMarkers(sp8);
        sp8.addPlot("",base.getListSummary(), new ScatterPlotFunctions<>(this::group,this::diffPNWCPOPercent,Summary::getGapPNW)).
                addLevel("","lightgray",0).
//                title("PWN Grouped Diff Percent (CPSat-CPO)/CPO (Colored by CP Gap Percent)").
        xlabel("Group").
                ylabel("Diff Percent").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp8",tex);

        ScatterPlot<Summary> sp9 = new ScatterPlot<>();
        diffPercentMarkers(sp9);
        sp9.addPlot("",base.getListSummary(), new ScatterPlotFunctions<>(this::group,this::diffNWCPOPercent,Summary::getGapNW)).
                addLevel("","lightgray",0).
//                title("NW Grouped Diff Percent (CPSat-CPO)/CPO (Colored by CP Gap Percent)").
        xlabel("Group").
                ylabel("Diff Percent").
                width(13).
                height(10).
                generate().
                fileLatex(getRoot(),"sp9",tex);



    }

    private int group(Summary s){
        return s.getNr()/10;
    }

    private int diffFS(Summary s){
        return s.getLocalFS()-s.getCpFS();
    }

    private double diffFSPercent(Summary s){
        return 100.0*(s.getLocalFS()-s.getCpFS())/s.getCpFS();
    }

    private int diffPNW(Summary s){
        return s.getLocalPNW()-s.getCpPNW();
    }

    private double diffPNWPercent(Summary s){
        return 100.0*(s.getLocalPNW()-s.getCpPNW())/s.getCpPNW();
    }

    private int diffNW(Summary s){
        return s.getLocalNW()-s.getCpNW();
    }

    private double diffNWPercent(Summary s){
        return 100.0*(s.getLocalNW()-s.getCpNW())/s.getCpNW();
    }

    private int diffFSCPO(Summary s){
        return s.getFsCPSatCost()-s.getFsCPOCost();
    }

    private int diffPNWCPO(Summary s){
        return s.getPnwCPSatCost()-s.getPnwCPOCost();
    }

    private int diffNWCPO(Summary s){
        return s.getNwCPSatCost()-s.getNwCPOCost();
    }

    private double diffFSCPOPercent(Summary s){
        return 100.0*(s.getFsCPSatCost()-s.getFsCPOCost())/s.getFsCPOCost();
    }

    private double diffPNWCPOPercent(Summary s){
        return 100.0*(s.getPnwCPSatCost()-s.getPnwCPOCost())/s.getPnwCPOCost();
    }

    private double diffNWCPOPercent(Summary s){
        return 100.0*(s.getNwCPSatCost()-s.getNwCPOCost())/s.getNwCPOCost();
    }

    private void markers(LinePlot<Summary> lp){
        lp.noMarkers().
                addMarker("20 Jobs","lightgray,pos=0.8",0).
                addMarker("30 Jobs","lightgray,pos=0.8",120).
                addMarker("50 Jobs","lightgray,pos=0.8",240).
                addMarker("100 Jobs","lightgray,pos=0.8",360).
                addMarker("3 Stages","lightgray,pos=0.75",0).
                addMarker("5","dashed,lightgray,pos=0.75",40).
                addMarker("10","dashed,lightgray,pos=0.75",80).
                addMarker("3","lightgray,pos=0.75",120).
                addMarker("5","dashed,lightgray,pos=0.75",160).
                addMarker("10","dashed,lightgray,pos=0.75",200).
                addMarker("3","lightgray,pos=0.75",240).
                addMarker("5","dashed,lightgray,pos=0.75",280).
                addMarker("10","dashed,lightgray,pos=0.75",320).
                addMarker("3","lightgray,pos=0.75",360).
                addMarker("5","dashed,lightgray,pos=0.75",400).
                addMarker("10","dashed,lightgray,pos=0.75",440).
                legendPos("north west");
    }

    private void groupMarkers(ScatterPlot<Summary> sp){
        sp.addLevel("CP Better","lightgray,pos=0.90",0).
                addMarker("20 Jobs","lightgray,pos=0.9",0).
                addMarker("3 stages","dotted,lightgray,pos=0.85",0).
                addMarker("5","dashed,lightgray,pos=0.85",4).
                addMarker("10","dashed,lightgray,pos=0.85",8).
                addMarker("3","dotted,lightgray,pos=0.85",12).
                addMarker("5","dashed,lightgray,pos=0.85",16).
                addMarker("10","dashed,lightgray,pos=0.85",20).
                addMarker("3","dotted,lightgray,pos=0.85",24).
                addMarker("5","dashed,lightgray,pos=0.85",28).
                addMarker("10","dashed,lightgray,pos=0.85",32).
                addMarker("3","dotted,lightgray,pos=0.85",36).
                addMarker("5","dashed,lightgray,pos=0.85",40).
                addMarker("10","dashed,lightgray,pos=0.85",44).
                addMarker("30 Jobs","lightgray,pos=0.9",12).
                addMarker("50 Jobs","lightgray,pos=0.9",24).
                addMarker("100 Jobs","lightgray,pos=0.9",36).
                addLabel("Capa","lightgray",-3,-10).
                addLabel("10","lightgray",0,-10).
                addLabel("20","lightgray",1,-10).
                addLabel("30","lightgray",2,-10).
                addLabel("50","lightgray",3,-10).
                addLabel("Local Better","lightgray",48,-10);
    }

    private void diffMarkers(ScatterPlot<Summary> sp){
        sp.addLevel("","lightgray",0).
                addMarker("20 Jobs","lightgray,pos=0.9",0).
                addMarker("3 stages","dotted,lightgray,pos=0.85",0).
                addMarker("5","dashed,lightgray,pos=0.85",4).
                addMarker("10","dashed,lightgray,pos=0.85",8).
                addMarker("3","dotted,lightgray,pos=0.85",12).
                addMarker("5","dashed,lightgray,pos=0.85",16).
                addMarker("10","dashed,lightgray,pos=0.85",20).
                addMarker("3","dotted,lightgray,pos=0.85",24).
                addMarker("5","dashed,lightgray,pos=0.85",28).
                addMarker("10","dashed,lightgray,pos=0.85",32).
                addMarker("3","dotted,lightgray,pos=0.85",36).
                addMarker("5","dashed,lightgray,pos=0.85",40).
                addMarker("10","dashed,lightgray,pos=0.85",44).
                addMarker("10","dotted,lightgray,pos=0.8",0).
                addMarker("20","dotted,lightgray,pos=0.75",1).
                addMarker("30","dotted,lightgray,pos=0.8",2).
                addMarker("50","dotted,lightgray,pos=0.75",3).
                addMarker("30 Jobs","lightgray,pos=0.9",12).
                addMarker("50 Jobs","lightgray,pos=0.9",24).
                addMarker("100 Jobs","lightgray,pos=0.9",36).
//                addLabel("Capa","lightgray",-3,-10).
        addLabel("CPO Better","lightgray",5,50).
                addLabel("CPSat Better","lightgray",5,-50);

    }

    private void diffPercentMarkers(ScatterPlot<Summary> sp){
        sp.addLevel("","lightgray",0).
                addMarker("20 Jobs","lightgray,pos=0.9",0).
                addMarker("3 stages","dotted,lightgray,pos=0.85",0).
                addMarker("5","dashed,lightgray,pos=0.85",4).
                addMarker("10","dashed,lightgray,pos=0.85",8).
                addMarker("3","dotted,lightgray,pos=0.85",12).
                addMarker("5","dashed,lightgray,pos=0.85",16).
                addMarker("10","dashed,lightgray,pos=0.85",20).
                addMarker("3","dotted,lightgray,pos=0.85",24).
                addMarker("5","dashed,lightgray,pos=0.85",28).
                addMarker("10","dashed,lightgray,pos=0.85",32).
                addMarker("3","dotted,lightgray,pos=0.85",36).
                addMarker("5","dashed,lightgray,pos=0.85",40).
                addMarker("10","dashed,lightgray,pos=0.85",44).
                addMarker("10","dotted,lightgray,pos=0.8",0).
                addMarker("20","dotted,lightgray,pos=0.75",1).
                addMarker("30","dotted,lightgray,pos=0.8",2).
                addMarker("50","dotted,lightgray,pos=0.75",3).
                addMarker("30 Jobs","lightgray,pos=0.9",12).
                addMarker("50 Jobs","lightgray,pos=0.9",24).
                addMarker("100 Jobs","lightgray,pos=0.9",36).
//                addLabel("Capa","lightgray",-3,-10).
        addLabel("CPO Better","lightgray",5,3).
                addLabel("CPSat Better","lightgray",5,-3);

    }


}
