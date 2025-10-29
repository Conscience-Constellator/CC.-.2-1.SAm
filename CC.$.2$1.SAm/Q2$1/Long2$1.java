package CC.$.Q2$1;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q2$1_LMNt.Q2$1;

public interface Long2$1
//		extends Q2$1
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	long Long2$1(long A,long B);

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void Long2$1(
		long[] A,
		long[] B,
		long[] Rsult)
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
		default long[] Long2$1(
			long[] A,
			long[] B)
		{
			long[] Rsult=new long[A.length];

			Long2$1(A,B,Rsult);

			return Rsult;
		}
}