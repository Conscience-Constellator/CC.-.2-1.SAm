package CC.$.Q2$1;


import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

//import CC.$.Q2$1_LMNt.Q2$1;

public interface ChR2$1
//	extends Q2$1
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	char ChR2$1(char A,char B);

	@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default void ChR2$1(
		char[] A,
		char[] B,
		char[] Rsult)
	{
		for(int IndX=0;
			IndX<A.length;
			IndX+=1)
		{
			Rsult[IndX]=ChR2$1(
			A[IndX],
			B[IndX]);
		}
	}
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		default char[] ChR2$1(
			char[] A,
			char[] B)
		{
			char[] Rsult=new char[A.length];

			ChR2$1(A,B,Rsult);

			return Rsult;
		}
}