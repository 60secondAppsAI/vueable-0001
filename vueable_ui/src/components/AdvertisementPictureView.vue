<template> 


    <div>
        <div class="row card-container">
            <div class="col advertisement-card" v-for="advertisement in advertisements" :key="advertisement.advertisementId">
                <div class="advertisement-info">
                
                         <div class="advertisement-image">
                            <img :src="require('@/assets/a01.png')" alt="Advertisement image" class="advertisement-img" />
                        </div>

        		<div class="advertisement-name"><a :href="'#advertisement/' +  advertisement.advertisementId"  target="_blank" class="advertisement-link">{{ advertisement.companyName }}</a></div>
		  	        		<div class="advertisement-detail">{{ advertisement.price }}</div>
	        		<div class="advertisement-detail">{{ advertisement.content }}</div>
	        		<div class="advertisement-detail">{{ advertisement.displayDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        advertisements: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.advertisement-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.advertisement-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.advertisement-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.advertisement-info {
    margin-top: 0px;
}

.advertisement-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.advertisement-details p {
    margin-top: 0px;
    text-align: left;
}

.advertisement-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.advertisement-image {
	height: 200px;

}

.advertisement-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
