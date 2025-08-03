
var url_wms = "http://localhost:8081/geoserver/ttk_pg/wms";
var url_wfs = "http://localhost:8081/geoserver/ttk_pg/wfs";


var map = L.map("map", {
    zoomControl: true,
    maxZoom: 50,
    minZoom: 3
    }
).fitBounds([
    [20.61142322792599, 106.38637028789354],
    [20.778631818033, 106.6135772544507],
]);


var osmLayer = L.tileLayer(
    "https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png",
    {
        maxZoom: 19,
        attribution:
            '&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors',
    }
).addTo(map);




var wms_cong = L.Geoserver.wms(url_wms, {
    layers: `ttk_pg:cong_point`,
});

var wms_cong_duoi = L.Geoserver.wms(url_wms, {
    layers: `ttk_pg:cong_duoi_de_point`,
});

var wms_diem_xa_thai = L.Geoserver.wms( L.Geoserver.wms, {
    layers: `ttk_pg:diem_xa_thai_point`,
});

wms_cong.addTo(map);
wms_cong_duoi.addTo(map);
wms_diem_xa_thai.addTo(map);

//wfs
var wfs_cong = L.Geoserver.wfs(url_wfs, {
    layers: `ttk_pg:cong_point`,
    style: {
        color: "red",
        fillOpacity: 0,
        opacity: 1,
        stockWidth: 0.5,
    },
    onEachFeature: function (f, l) {
        console.log(JSON.stringify(f.properties,null,' '))
        //l.bindPopup('<pre>'+JSON.stringify(f.properties,null,' ')+'</pre>');
        // l.bindPopup('<pre>'+JSON.stringify(f.properties,null,' ').replace(/[\{\}"]/g,'')+'</pre>');
    },
});

var wfs_cong_duoi = L.Geoserver.wfs(url_wfs, {
    layers: `ttk_pg:cong_duoi_de_point`,
    style: {
        color: "black",
        fillOpacity: 0,
        opacity: 1,
        stockWidth: 0.5,
    },
    onEachFeature: function (f, l) {
        console.log(JSON.stringify(f.properties,null,' '))
        //l.bindPopup('<pre>'+JSON.stringify(f.properties,null,' ')+'</pre>');
    },
});

var wfs_diem_xa_thai = L.Geoserver.wfs(url_wfs, {
    layers: `ttk_pg:diem_xa_thai_point`,
    style: {
        color: "green",
        fillOpacity: 0,
        opacity: 1,
        stockWidth: 0.5,
    },
    onEachFeature: function (f, l) {
        console.log(JSON.stringify(f.properties,null,' '))
        //l.bindPopup('<pre>'+JSON.stringify(f.properties,null,' ')+'</pre>');
    },
});


wfs_cong.addTo(map);
wfs_cong_duoi.addTo(map);
wfs_diem_xa_thai.addTo(map);

//legend
var legend = L.Geoserver.legend(url_wms, {
    layers: `tajikistan:cong_point`,
});
legend.addTo(map);