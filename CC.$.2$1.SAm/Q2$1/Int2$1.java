package CC.$.Q2$1;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
//import CC.$.Q2$1_LMNt.Q2$1;

public interface Int2$1
//	extends Q2$1
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	int Int2$1(int A,int B);

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Int2$1(
		int[] A,
		int[] B,
		int[] Rsult)
	{
		for(int IndX=0;
			IndX<A.length;
			IndX+=1)
		{
			Rsult[IndX]=
			A[IndX]&
			B[IndX];
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default int[] Int2$1(
			int[] A,
			int[] B)
		{
			int[] Rsult=new int[A.length];

			Int2$1(A,B,Rsult);

			return Rsult;
		}
}