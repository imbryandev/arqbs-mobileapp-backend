package com.arquitecsoft.ws.businesssuiteapp.orders.application.usecases;

import com.arquitecsoft.ws.businesssuiteapp.integrations.domain.models.response.SetFileUrlResponse;
import com.arquitecsoft.ws.businesssuiteapp.orders.application.services.OrderService;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.Order;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.UploadOrderPhotosBucketRequest;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.response.SetOrdersTechnicianResponse;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.ActivityItem;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.AdditionalDataActivity;
import com.arquitecsoft.ws.businesssuiteapp.configurations.orders.domain.models.SerialItem;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.models.request.SetOrdersTechnicianRequest;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.in.SetOrdersTechnicianUseCase;
import com.arquitecsoft.ws.businesssuiteapp.orders.domain.ports.out.SetOrdersTechnicianOutport;
import com.arquitecsoft.ws.businesssuiteapp.util.enums.AttentionEnum;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.arquitecsoft.ws.businesssuiteapp.util.Util.log;

public class SetOrdersTechnicianUseCaseImp implements SetOrdersTechnicianUseCase {
    static final String TAG = SetOrdersTechnicianUseCaseImp.class.getSimpleName();
    private final SetOrdersTechnicianOutport setOrdersTechnicianOutport;
    private Gson gson;
    public OrderService orderService;

    public SetOrdersTechnicianUseCaseImp(SetOrdersTechnicianOutport setOrdersTechnicianOutport) {
        this.setOrdersTechnicianOutport = setOrdersTechnicianOutport;
    }

    @Override
    public SetOrdersTechnicianResponse setOrdersTechnician(SetOrdersTechnicianRequest request) throws Exception {
        log(TAG, "setOrdersTechnician request params: " + gson.toJson(request));
        String methodName = "setOrdersTechnician";

        try {
            String listaOrdenes = request.getOrdersList();
            String listaDatoAdicAct = request.getAddiDataActList();
            String listaDatoAdicActAnterior = request.getLastAddiDataActList();
            String listaItemAct = request.getItemActList();
            String listaItemActAnterior = request.getLastItemActList();
            String listaItemActAdi = request.getAddiItemActList();

            if (listaOrdenes == null) {
                throw new NullPointerException("Null parameters found");
            }

            Type listTypeObject;
            ArrayList<SetOrdersTechnicianResponse> listRespuestaOrdenes;
            ArrayList<Order> listParamOrdenes;

            // XML Datos DatoAdicionalActividad
            String sbDatoAdicActXMLIni;
            String sbDatoAdicActXMLBody;
            String sbDatoAdicActAnteXMLIni;
            String sbDatoAdicActAnteXMLBody;
            String sbDatAdiXMLFin;

            // XML Datos ItemActividad
            String sbItemActXMLIni;
            String sbItemActXMLBody;
            String sbItemActAnteXMLIni;
            String sbItemActAnteXMLBody;
            String sbItemActXMLFin;

            int contValue = 19; // Número de parámetros de entrada: inu | isb | icu | in | id | ixml
            long idGrupoAct = 0;
            long idGrupoActAnte = 0;
            int contParam;

            listTypeObject = new TypeToken<ArrayList<Order>>() {}.getType();
            //listParamOrdenes = gson.fromJson(listaOrdenes, listTypeObject);
            listRespuestaOrdenes = new ArrayList<>();

            //Util.log(TAG, methodName + " ORDEN " + listaOrdenes);
            //Orden
            Order order = gson.fromJson(listaOrdenes, Order.class); // Se recibe solo una orden
            log(TAG, "setOrdersTechnician JSON Orden: " + listaOrdenes);

            //for (Orden orden : listParamOrdenes) {

            // Convierte datosDatoAdicionalActividad a XML
            sbDatoAdicActXMLIni = "&lt;?xml version=&quot;1.0&quot; encoding=&quot;UTF-8&quot;?> &#xA; &lt;DatosXOrden>&#xA; ";
            sbDatoAdicActAnteXMLIni = "&lt;?xml version=&quot;1.0&quot; encoding=&quot;UTF-8&quot;?> &#xA; &lt;DatosXOrden>&#xA; ";
            sbDatoAdicActXMLBody = "";
            sbDatoAdicActAnteXMLBody = "";
            sbDatAdiXMLFin = "&lt;/DatosXOrden>";

            // *** Lista DatoAdicionalActividad ***
            listTypeObject = new TypeToken<List<AdditionalDataActivity>>() {}.getType();

            List<AdditionalDataActivity> datAdiList = null;
            if (listaDatoAdicAct != null) {
                datAdiList = gson.fromJson(listaDatoAdicAct, listTypeObject);
            } else {
                datAdiList = new ArrayList<>();
            }

            // *** Lista AdditionalDataActivity anterior ***
            List<AdditionalDataActivity> datAdiAnteList = null;
            if (listaDatoAdicActAnterior != null) {
                datAdiAnteList = gson.fromJson(listaDatoAdicActAnterior, listTypeObject);
            } else {
                datAdiAnteList = new ArrayList<>();
            }

            if(!datAdiList.isEmpty()) {
                contParam = 0;
                //Recorre la lista de datos AdditionalDataActivity
                for (AdditionalDataActivity additionalDataActivity : datAdiList) {
                    ++contParam;
                    //Validar el tipo de datos
                    if (additionalDataActivity.isNUMBER()) {
                        sbDatoAdicActXMLBody = sbDatoAdicActXMLBody.concat("&lt;Attribute Group=&quot;"
                                + additionalDataActivity.getOtGroupId()
                                + "&quot; Order=&quot;" + contParam
                                + "&quot; Name=&quot;" + additionalDataActivity.getAdditionalActivityDataId()
                                + "&quot; Detail=&quot;" + additionalDataActivity.getQuantity() + "&quot;/>&#xA;");
                    } else {
                        sbDatoAdicActXMLBody = sbDatoAdicActXMLBody.concat("&lt;Attribute Group=&quot;"
                                + additionalDataActivity.getOtGroupId()
                                + "&quot; Order=&quot;" + contParam
                                + "&quot; Name=&quot;" + additionalDataActivity.getAdditionalActivityDataId()
                                + "&quot; Detail=&quot;" + additionalDataActivity.getStringValue() + "&quot;/>&#xA;");
                    }

                    idGrupoAct = additionalDataActivity.getOtGroupId();
                }
                // Concatena los datos DatoAdicionalActividad
                sbDatoAdicActXMLIni = sbDatoAdicActXMLIni + sbDatoAdicActXMLBody + sbDatAdiXMLFin;
            } else {
                sbDatoAdicActXMLIni = "";
            }

            if(!datAdiList.isEmpty()) {
                // Recorre la lista de datos DatoAdicionalActividad Anterior
                contParam = 0;
                for (AdditionalDataActivity additionalDataActivity : datAdiAnteList) {
                    ++contParam;
                    //Validar el tipo de datos
                    if (additionalDataActivity.isNUMBER()) {
                        sbDatoAdicActAnteXMLBody = sbDatoAdicActAnteXMLBody.concat(
                                "&lt;Attribute Group=&quot;" + additionalDataActivity.getDataGroupId()
                                        + "&quot; Order=&quot;" + contParam
                                        + "&quot; Name=&quot;" + additionalDataActivity.getAdditionalActivityDataId()
                                        + "&quot; Detail=&quot;" + additionalDataActivity.getQuantity() + "&quot;/>&#xA;");
                    } else {
                        sbDatoAdicActAnteXMLBody = sbDatoAdicActAnteXMLBody.concat(
                                "&lt;Attribute Group=&quot;" + additionalDataActivity.getDataGroupId()
                                        + "&quot; Order=&quot;" + contParam
                                        + "&quot; Name=&quot;" + additionalDataActivity.getAdditionalActivityDataId()
                                        + "&quot; Detail=&quot;" + additionalDataActivity.getStringValue() + "&quot;/>&#xA;");
                    }

                    idGrupoActAnte = additionalDataActivity.getOtGroupId();
                }
                // Concatena los datos DatoAdicionalActividad anterior
                sbDatoAdicActAnteXMLIni = sbDatoAdicActAnteXMLIni + sbDatoAdicActAnteXMLBody + sbDatAdiXMLFin;
            } else {
                sbDatoAdicActAnteXMLIni = "";
            }

            // Convierte ItemActividad a XML
            sbItemActXMLIni = "&lt;?xml version=&quot;1.0&quot; encoding=&quot;UTF-8&quot;?> &#xA; &lt;itemXOrden>&#xA; ";
            sbItemActAnteXMLIni = "&lt;?xml version=&quot;1.0&quot; encoding=&quot;UTF-8&quot;?> &#xA; &lt;itemXOrden>&#xA; ";
            sbItemActXMLBody = "";
            sbItemActAnteXMLBody = "";
            sbItemActXMLFin = "&lt;/itemXOrden>";

            // *** Lista DatoAdicionalActividad ***
            listTypeObject = new TypeToken<List<ActivityItem>>() {}.getType();
            List<ActivityItem> itemActividadList = null;
            if (listaItemAct != null) {
                itemActividadList = gson.fromJson(listaItemAct, listTypeObject);
            } else {
                itemActividadList = new ArrayList<>();
            }

            List<ActivityItem> itemActividadAnteList = null;
            if (listaItemActAnterior != null) {
                itemActividadAnteList = gson.fromJson(listaItemActAnterior, listTypeObject);
            } else {
                itemActividadAnteList = new ArrayList<>();
            }

            if(!itemActividadList.isEmpty()) {
                contParam = 0;
                //Recorre la lista de items por actividad Actual
                for (ActivityItem itemActividad : itemActividadList) {
                    String SerialXML = "";
                    ++contParam;
                    if(itemActividad.getItemSerialList() != null){
                        for( SerialItem iS : itemActividad.getItemSerialList()) {
                            SerialXML = SerialXML.concat("&lt;Serial Item=&quot;" + iS.getItemId() + "&quot; Codigo=&quot;" + iS.getSerial() + "&quot;/>");
                        }
                    }
                    sbItemActXMLBody = sbItemActXMLBody.concat("&lt;Attribute "
                            + "Order=&quot;" + contParam + "&quot; "
                            + "Orden=&quot;" + itemActividad.getOrderTrabId() + "&quot; "
                            + "Name=&quot;" + itemActividad.getActivityId() + "&quot; "
                            + "VlrVenta=&quot;" + itemActividad.getSaleValue() + "&quot; "
                            + "VlrCosto=&quot;" + itemActividad.getCostValue() + "&quot; "
                            + "Cantidad=&quot;" + itemActividad.getQuantity() + "&quot; "
                            + "Item=&quot;" + itemActividad.getItemId() + "&quot; "
                            //+ "Empresa=&quot;1052&quot; "
                            + "Empresa=&quot;" + itemActividad.getCompanyId() + "&quot; "
                            + "Bodega=&quot;" + itemActividad.getWarehouseId() + "&quot; "
                            + "NoCobro=&quot;" + itemActividad.getNoCharge() + "&quot; "
                            /*+ "Empresa=&quot;1&quot; " // 1
                            + "Bodega=&quot;1&quot; " // 1
                            + "NoCobro=&quot;N&quot; " // N*/
                            + "NuCuotas=&quot;1&quot; "
                            + "Detail=&quot;" + itemActividad.getQuantity() + "&quot;>" +
                            SerialXML +
                            "&lt;/Attribute>&#xA;");
                }

                //Concatena los datos
                sbItemActXMLIni = sbItemActXMLIni + sbItemActXMLBody + sbItemActXMLFin;
            } else {
                sbItemActXMLIni = null;
            }

            if(!itemActividadAnteList.isEmpty()) {
                contParam = 0;
                //Recorre la lista de items por actividad Anterior
                for (ActivityItem itemActividad : itemActividadAnteList) {
                    ++contParam;
                    sbItemActAnteXMLBody = sbItemActAnteXMLBody.concat("&lt;Attribute "
                            + "Order=&quot;" + contParam + "&quot; "
                            + "Orden=&quot;" + itemActividad.getOrderTrabId() + "&quot; "
                            + "Name=&quot;" + itemActividad.getActivityItemId() + "&quot; "
                            + "VlrVenta=&quot;" + itemActividad.getSaleValue() + "&quot; "
                            + "VlrCosto=&quot;" + itemActividad.getCostValue() + "&quot; "
                            + "Cantidad=&quot;" + itemActividad.getQuantity() + "&quot; "
                            + "Item=&quot;" + itemActividad.getItemId() + "&quot; "
                            //+ "Empresa=&quot;1052&quot; "
                            + "Empresa=&quot;" + itemActividad.getCompanyId() + "&quot; "
                            + "Bodega=&quot;" + itemActividad.getWarehouseId() + "&quot; "
                            + "NoCobro=&quot;" + itemActividad.getNoCharge() + "&quot; "
                            /*+ "Empresa=&quot;1&quot; " // 1
                            + "Bodega=&quot;1&quot; " // 1
                            + "NoCobro=&quot;N&quot; " // N*/
                            + "NuCuotas=&quot;1&quot; "
                            + "Detail=&quot;" + itemActividad.getQuantity() + "&quot;/>&#xA;");
                }

                //Concatena los datos
                sbItemActAnteXMLIni = sbItemActAnteXMLIni + sbItemActAnteXMLBody + sbItemActXMLFin;
            } else {
                sbItemActAnteXMLIni = null;
            }

            //Se imprimen los paremetros antes de ejecutar
            log(TAG, "setOrdersTechnician XML sbDatoAdicActXMLIni = " + sbDatoAdicActXMLIni);
            log(TAG, "setOrdersTechnician XML sbDatoAdicActAnteXMLIni = " + sbDatoAdicActAnteXMLIni);

            log(TAG, "setOrdersTechnician XML sbItemActXMLIni = " + sbItemActXMLIni);
            log(TAG, "setOrdersTechnician XML sbItemActAnteXMLIni = " + sbItemActAnteXMLIni);

            log(TAG, "setOrdersTechnician TERMINA CONVERSIÓN XML");

            SetOrdersTechnicianResponse setOrdersTechnicianResponse = setOrdersTechnicianOutport.setOrdersTechnician(order, sbDatoAdicActXMLIni, sbDatoAdicActAnteXMLIni, sbItemActXMLIni, sbItemActAnteXMLIni);

            SetFileUrlResponse setFileUrlResponse;
            int contPhoto = 0;

            //Verifica si se deben enviar imagenes de las órdenes al directorio
            for (String foto : order.getPhotos()) {
                contPhoto++;

                if (setOrdersTechnicianResponse.getErrorCode() == 1 && !foto.equalsIgnoreCase("NULL")) {
                    String fileName = "img_" + Objects.requireNonNull(AttentionEnum.getAttentionEnumById(1)).getName() + "_" + order.getOrderId() + "_" + contPhoto + ".jpg";

                    UploadOrderPhotosBucketRequest updPhotoRequest = new UploadOrderPhotosBucketRequest(order.getOrderId(), foto, fileName, methodName);
                    setFileUrlResponse = orderService.uploadPhotoBucket(updPhotoRequest);

                    if(setFileUrlResponse != null && setFileUrlResponse.getErrorId() == 0) {
                        log(TAG, "Upload image " + contPhoto + " successfully");
                    }else{
                        log(TAG, "Upload image " + contPhoto + " failed");
                    }
                }
            }
            log(TAG, "setOrdersTechnician TERMINA Response = " + gson.toJson(setOrdersTechnicianResponse));

            return setOrdersTechnicianResponse;

        } catch(Exception ex) {
            log(TAG, "setOrdersTechnician ERROR", ex);

            throw ex;
        }
    }
}
