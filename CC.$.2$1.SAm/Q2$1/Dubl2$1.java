package CC.$.Q2$1;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q2$1_LMNt.Q2$1;

public interface Dubl2$1
//	extends Q2$1
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	double Dubl2$1(double A,double B);

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Dubl2$1(
		double[] A,
		double[] B,
		double[] Rsult)
	{
		for(int IndX=0;
			IndX<Rsult.length;
			IndX+=1)
		{
			Rsult[IndX]=Dubl2$1(
			A[IndX],
			B[IndX]);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default double[] Dubl2$1(
			double[] A,
			double[] B)
		{
			double[] Rsult=new double[A.length];

			Dubl2$1(A,B,Rsult);

			return Rsult;
		}
}