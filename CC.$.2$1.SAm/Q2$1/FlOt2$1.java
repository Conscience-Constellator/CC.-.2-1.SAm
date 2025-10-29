package CC.$.Q2$1;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q2$1_LMNt.Q2$1;

public interface FlOt2$1
//	extends Q2$1
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	float FlOt2$1(float A,float B);

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void FlOt2$1(
		float[] A,
		float[] B,
		float[] Rsult)
	{
		for(int IndX=0;
			IndX<Rsult.length;
			IndX+=1)
		{
			Rsult[IndX]=FlOt2$1(
			A[IndX],
			B[IndX]);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default float[] FlOt2$1(
			float[] A,
			float[] B)
		{
			float[] Rsult=new float[A.length];

			FlOt2$1(A,B,Rsult);

			return Rsult;
		}
}