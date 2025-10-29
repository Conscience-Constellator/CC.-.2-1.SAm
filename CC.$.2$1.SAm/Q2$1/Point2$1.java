package CC.$.Q2$1;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;
//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

public interface Point2$1<Qq$q_Typ,qQ$q_Typ,qq$Q_Typ>
{
//	Clas_Rap Class=Init_StRt(Point2$1.class
//		,Clas_Rap.class
//	);/*Dep ?done*/

	@Lin_DclAr
	qq$Q_Typ Point2$1(Qq$q_Typ A,qQ$q_Typ B);

	default qq$Q_Typ[] Point2$1_List(
		qq$Q_Typ[] Rsult,
		Qq$q_Typ A,
		qQ$q_Typ[] B)
	{
		for(int IndX=0;
			IndX<Rsult.length;
			IndX+=1)
		{
			Rsult[IndX]=Point2$1(
				A,
				B[IndX]);
		}

		return Rsult;
	}
	default qq$Q_Typ[] Point2$1_List(
		qq$Q_Typ[] Rsult,int Of,
		Qq$q_Typ A,
		qQ$q_Typ[] B)
	{
		for(int IndX=0;
			IndX<Rsult.length;
			IndX+=1,Of+=1)
		{
			Rsult[Of]=Point2$1(
				A,
				B[IndX]);
		}

		return Rsult;
	}
//		default qq$Q_Typ[] Bind(
//			Qq$q_Typ A,
//			qQ$q_Typ[] B)
//		{
//			qq$Q_Typ[] Rsult=New_ArA[B.length];
//
//			Bind(Rsult,A,Dlimitr,B);
//
//			return Rsult;
//		}
	default qq$Q_Typ[] Point2$1_List(
		qq$Q_Typ[] Rsult,
		Qq$q_Typ[] A,
		qQ$q_Typ[] B)
	{
		for(int IndX=0;
			IndX<Rsult.length;
			IndX+=1)
		{
			Rsult[IndX]=Point2$1(
				A[IndX],
				B[IndX]);
		}

		return Rsult;
	}
	default qq$Q_Typ[] Point2$1_List(
		qq$Q_Typ[] Rsult,int Of,
		Qq$q_Typ[] A,
		qQ$q_Typ[] B)
	{
		for(int IndX=0;
			IndX<Rsult.length;
			IndX+=1,Of+=1)
		{
			Rsult[Of]=Point2$1(
				A[IndX],
				B[IndX]);
		}

		return Rsult;
	}
//		default qq$Q_Typ[] Point2$1_List(Qq$q_Typ[] A,qQ$q_Typ[] B)
//		{
//			qq$Q_Typ[] Rsult=New_ArA[B.length];
//
//			Point2$1_List(Rsult,A,B);
//
//			return Rsult;
//		}
}